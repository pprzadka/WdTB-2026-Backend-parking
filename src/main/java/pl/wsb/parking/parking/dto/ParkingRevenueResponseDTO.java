package pl.wsb.parking.parking.dto;

import pl.wsb.parking.reservation.repository.ParkingRevenue;

import java.math.BigDecimal;

/** LAB 05: jeden wiersz raportu P3 („ile rezerwacji i jaki przychód na parking”) jako DTO zamiast projekcji z repozytorium. */
public class ParkingRevenueResponseDTO {

    private final String parkingName;
    private final long reservations;
    private final BigDecimal revenue;

    public ParkingRevenueResponseDTO(String parkingName, long reservations, BigDecimal revenue) {
        this.parkingName = parkingName;
        this.reservations = reservations;
        this.revenue = revenue;
    }

    public static ParkingRevenueResponseDTO from(ParkingRevenue row) {
        return new ParkingRevenueResponseDTO(row.getParkingName(), row.getReservations(), row.getRevenue());
    }

    public String getParkingName() { return parkingName; }
    public long getReservations() { return reservations; }
    public BigDecimal getRevenue() { return revenue; }
}
