package pl.wsb.parking.vehicle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.parking.vehicle.entity.Vehicle;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // P1: pojazdy użytkownika o podanej nazwie, od najnowszego rocznika.
    // Owner_Username przechodzi przez relację Vehicle.owner do kolumny app_user.username
    List<Vehicle> findByOwner_UsernameOrderByProductionYearDesc(String username);
}
