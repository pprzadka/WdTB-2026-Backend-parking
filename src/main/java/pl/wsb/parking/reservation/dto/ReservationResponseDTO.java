package pl.wsb.parking.reservation.dto;

import pl.wsb.parking.reservation.entity.Reservation;
import pl.wsb.parking.reservation.entity.ReservationStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** LAB 05: rezerwacja tak, jak widzi ją klient API (zamiast encji Reservation). */
public class ReservationResponseDTO {

    private final Long id;
    private final String licensePlate;
    private final String parkingName;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final ReservationStatus status;
    private final BigDecimal totalPrice;

    public ReservationResponseDTO(Long id, String licensePlate, String parkingName, LocalDateTime startTime,
                                  LocalDateTime endTime, ReservationStatus status, BigDecimal totalPrice) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.parkingName = parkingName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.totalPrice = totalPrice;
    }

    // mapowanie encja → DTO w jednym miejscu; wołane w serwisie (wewnątrz transakcji, bo relacje są LAZY)
    public static ReservationResponseDTO from(Reservation r) {
        return new ReservationResponseDTO(r.getId(), r.getVehicle().getLicensePlate(), r.getParking().getName(),
                r.getStartTime(), r.getEndTime(), r.getStatus(), r.getTotalPrice());
    }

    public Long getId() { return id; }
    public String getLicensePlate() { return licensePlate; }
    public String getParkingName() { return parkingName; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public ReservationStatus getStatus() { return status; }
    public BigDecimal getTotalPrice() { return totalPrice; }
}
