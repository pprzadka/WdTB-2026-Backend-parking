package pl.wsb.parking.reservation.repository;

import java.math.BigDecimal;

/**
 * Projekcja P3: jeden wiersz zestawienia „rezerwacje i przychód na parking”. To nie encja, tylko kształt wyniku zapytania;
 * Spring Data wypełnia gettery wartościami o tych samych aliasach co w select (as parkingName → getParkingName()).
 */
public interface ParkingRevenue {

    String getParkingName();

    long getReservations();

    BigDecimal getRevenue();
}
