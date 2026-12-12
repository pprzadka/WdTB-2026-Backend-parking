package pl.wsb.parking.parking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.parking.parking.entity.Parking;

import java.time.LocalDateTime;
import java.util.List;

public interface ParkingRepository extends JpaRepository<Parking, Long> {

    // P2: parkingi z co najmniej jedną rezerwacją (nieanulowaną) zaczynającą się w okresie [from, to).
    // distinct: parking z kilkoma pasującymi rezerwacjami pojawia się raz
    @Query("""
            select distinct p
            from Reservation r join r.parking p
            where r.startTime >= :from and r.startTime < :to
              and r.status <> pl.wsb.parking.reservation.entity.ReservationStatus.CANCELLED
            order by p.name
            """)
    List<Parking> withReservationsStartingBetween(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);

    // LAB 05: reguła przy dodawaniu parkingu, nazwa nie może się powtarzać
    boolean existsByNameIgnoreCase(String name);
}
