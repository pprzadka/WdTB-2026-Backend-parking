package pl.wsb.parking.parking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.parking.parking.entity.Parking;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2ParkingRepositoryTest {

    @Autowired
    private ParkingRepository parkings;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Które parkingi mają co najmniej jedną rezerwację rozpoczynającą się w podanym okresie? Każdy parking tylko raz.")
    void p2ParkingsWithReservations() {
        // data.sql + p2.sql: Galeria Mokotów ma dwie nieanulowane rezerwacje (20.11 i 21.11), Parking Centrum jedną (21.11),
        // Stadion Narodowy żadnej
        List<Parking> found = parkings.withReservationsStartingBetween(
                LocalDateTime.of(2026, 11, 20, 0, 0), LocalDateTime.of(2026, 11, 23, 0, 0));

        // Galeria raz mimo dwóch rezerwacji (distinct), kolejność alfabetyczna
        assertThat(found).extracting(Parking::getName).containsExactly("Galeria Mokotów", "Parking Centrum");
    }

    @Test
    @DisplayName("P2 Anulowana rezerwacja się nie liczy")
    void p2CancelledReservationIgnored() {
        // 22.11 jest tylko anulowana rezerwacja na Galerii Mokotów
        assertThat(parkings.withReservationsStartingBetween(
                LocalDateTime.of(2026, 11, 22, 0, 0), LocalDateTime.of(2026, 11, 23, 0, 0))).isEmpty();
    }
}
