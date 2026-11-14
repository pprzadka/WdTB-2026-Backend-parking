package pl.wsb.parking.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.parking.reservation.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /** Rezerwacje pojazdu o podanej tablicy rejestracyjnej (przez relację vehicle). */
    List<Reservation> findByVehicle_LicensePlate(String licensePlate);

    /** Rezerwacje na parkingu o podanej nazwie (przez relację parking). */
    List<Reservation> findByParking_Name(String name);
}
