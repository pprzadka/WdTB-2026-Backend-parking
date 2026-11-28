package pl.wsb.parking.vehicle.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.parking.vehicle.entity.Vehicle;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1VehicleRepositoryTest {

    @Autowired
    private VehicleRepository vehicles;

    @Test
    @DisplayName("P1 Jakie pojazdy ma zarejestrowane użytkownik o podanej nazwie użytkownika? Od najnowszego rocznika.")
    void p1VehiclesOfUser() {
        List<Vehicle> found = vehicles.findByOwner_UsernameOrderByProductionYearDesc("jan_kowalski");

        // data.sql: jan_kowalski ma Skodę z 2020 i Golfa z 2018, Tesla należy do anna_nowak
        assertThat(found).extracting(Vehicle::getLicensePlate).containsExactly("WA12345", "PO98765");
    }

    @Test
    @DisplayName("P1 Użytkownik bez pojazdów: pusta lista")
    void p1UserWithoutVehicles() {
        assertThat(vehicles.findByOwner_UsernameOrderByProductionYearDesc("admin_root")).isEmpty();
    }
}
