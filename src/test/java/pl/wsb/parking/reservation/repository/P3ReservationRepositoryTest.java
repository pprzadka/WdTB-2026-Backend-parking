package pl.wsb.parking.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Ile rezerwacji i jaki przychód przypada na każdy parking? Od największej sumy.")
    void p3RevenuePerParking() {
        List<ParkingRevenue> rows = reservations.revenuePerParking();

        // data.sql + p3.sql (bez anulowanych):
        // Galeria Mokotów 1 rezerwacja, 52.00 (druga jest anulowana)
        // Parking Centrum 2 rezerwacje, 10.00 + 40.00 = 50.00 (więcej rezerwacji, ale mniejszy przychód)
        // Stadion Narodowy 0 rezerwacji, 0
        assertThat(rows).extracting(ParkingRevenue::getParkingName)
                .containsExactly("Galeria Mokotów", "Parking Centrum", "Stadion Narodowy");

        assertThat(rows.get(0).getReservations()).isEqualTo(1);
        assertThat(rows.get(0).getRevenue()).isEqualByComparingTo("52.00");

        assertThat(rows.get(1).getReservations()).isEqualTo(2);
        assertThat(rows.get(1).getRevenue()).isEqualByComparingTo("50.00");

        assertThat(rows.get(2).getReservations()).isZero();
        assertThat(rows.get(2).getRevenue()).isEqualByComparingTo("0");
    }
}
