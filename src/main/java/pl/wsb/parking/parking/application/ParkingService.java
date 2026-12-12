package pl.wsb.parking.parking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.parking.common.application.NotFoundException;
import pl.wsb.parking.parking.dto.NewParkingRequestDTO;
import pl.wsb.parking.parking.dto.ParkingResponseDTO;
import pl.wsb.parking.parking.dto.ParkingRevenueResponseDTO;
import pl.wsb.parking.parking.entity.Address;
import pl.wsb.parking.parking.entity.Parking;
import pl.wsb.parking.parking.repository.ParkingRepository;
import pl.wsb.parking.reservation.repository.ReservationRepository;

import java.util.List;

/** LAB 05: logika parkingów i raport P3. */
@Service
@Transactional(readOnly = true)
public class ParkingService {

    private final ParkingRepository parkings;
    private final ReservationRepository reservations;

    public ParkingService(ParkingRepository parkings, ReservationRepository reservations) {
        this.parkings = parkings;
        this.reservations = reservations;
    }

    // GET /api/parkings/{id}: jeden parking albo 404
    public ParkingResponseDTO byId(Long id) {
        Parking parking = parkings.findById(id)
                .orElseThrow(() -> new NotFoundException("Parking", id));
        return ParkingResponseDTO.from(parking);
    }

    // GET /api/parkings/revenue: raport P3 z LAB 04 (zapytanie GROUP BY w ReservationRepository)
    public List<ParkingRevenueResponseDTO> revenue() {
        return reservations.revenuePerParking().stream().map(ParkingRevenueResponseDTO::from).toList();
    }

    // POST /api/parkings: DTO żądania → reguła → encja → zapis → DTO odpowiedzi
    @Transactional
    public ParkingResponseDTO add(NewParkingRequestDTO request) {
        if (parkings.existsByNameIgnoreCase(request.getName())) {
            throw new ParkingNameTakenException(request.getName());
        }
        Parking parking = new Parking();
        parking.setName(request.getName());
        parking.setCapacity(request.getCapacity());
        parking.setHourlyRate(request.getHourlyRate());
        parking.setIsOpen(request.getOpen());
        parking.setAddress(new Address(request.getStreet(), request.getCity(), request.getPostalCode()));
        return ParkingResponseDTO.from(parkings.save(parking));
    }
}
