package pl.wsb.parking.reservation.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.parking.common.application.NotFoundException;
import pl.wsb.parking.parking.entity.Parking;
import pl.wsb.parking.parking.repository.ParkingRepository;
import pl.wsb.parking.reservation.dto.NewReservationRequestDTO;
import pl.wsb.parking.reservation.dto.ReservationResponseDTO;
import pl.wsb.parking.reservation.entity.Reservation;
import pl.wsb.parking.reservation.entity.ReservationStatus;
import pl.wsb.parking.reservation.repository.ReservationRepository;
import pl.wsb.parking.vehicle.entity.Vehicle;
import pl.wsb.parking.vehicle.repository.VehicleRepository;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

/** LAB 05 (osoba 1): logika rezerwacji. Kontroler woła tylko te metody, nigdy repozytorium. */
@Service
@Transactional(readOnly = true)
public class ReservationService {

    private final ReservationRepository reservations;
    private final VehicleRepository vehicles;
    private final ParkingRepository parkings;

    // zależności przez konstruktor (bez @Autowired na polach)
    public ReservationService(ReservationRepository reservations, VehicleRepository vehicles, ParkingRepository parkings) {
        this.reservations = reservations;
        this.vehicles = vehicles;
        this.parkings = parkings;
    }

    // GET /api/reservations: wszystkie rezerwacje jako DTO
    public List<ReservationResponseDTO> all() {
        return reservations.findAll().stream().map(ReservationResponseDTO::from).toList();
    }

    // POST /api/reservations: DTO żądania → sprawdzenie reguł → encja → zapis → DTO odpowiedzi
    @Transactional
    public ReservationResponseDTO book(NewReservationRequestDTO request) {
        Vehicle vehicle = vehicles.findById(request.getVehicleId())
                .orElseThrow(() -> new NotFoundException("Pojazd", request.getVehicleId()));
        Parking parking = parkings.findById(request.getParkingId())
                .orElseThrow(() -> new NotFoundException("Parking", request.getParkingId()));

        // reguły biznesowe: decyduje serwis, a nie kontroler
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new InvalidReservationPeriodException(request.getStartTime(), request.getEndTime());
        }
        if (!Boolean.TRUE.equals(parking.getIsOpen())) {
            throw new ParkingClosedException(parking.getName());
        }

        Reservation reservation = new Reservation();
        reservation.setVehicle(vehicle);
        reservation.setParking(parking);
        reservation.setStartTime(request.getStartTime());
        reservation.setEndTime(request.getEndTime());
        reservation.setStatus(ReservationStatus.NEW);
        reservation.setTotalPrice(price(parking, request));
        return ReservationResponseDTO.from(reservations.save(reservation));
    }

    // cena = stawka godzinowa × liczba rozpoczętych godzin
    private BigDecimal price(Parking parking, NewReservationRequestDTO request) {
        long minutes = Duration.between(request.getStartTime(), request.getEndTime()).toMinutes();
        long hours = (minutes + 59) / 60;
        return parking.getHourlyRate().multiply(BigDecimal.valueOf(hours));
    }
}
