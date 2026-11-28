package pl.wsb.parking.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.parking.reservation.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /** Rezerwacje pojazdu o podanej tablicy rejestracyjnej (przez relację vehicle). */
    List<Reservation> findByVehicle_LicensePlate(String licensePlate);

    /** Rezerwacje na parkingu o podanej nazwie (przez relację parking). */
    List<Reservation> findByParking_Name(String name);

    // P3: zestawienie GROUP BY; dla każdego parkingu liczba rezerwacji i przychód, od największego przychodu.
    // left join od parkingu: parking bez rezerwacji też jest w raporcie (0 rezerwacji, 0 zł);
    // warunek w on: anulowane rezerwacje nie liczą się ani do liczby, ani do przychodu.
    // Wynik to projekcja ParkingRevenue: aliasy w select = nazwy getterów
    @Query("""
            select p.name as parkingName, count(r) as reservations, coalesce(sum(r.totalPrice), 0) as revenue
            from Parking p left join p.reservations r
                 on r.status <> pl.wsb.parking.reservation.entity.ReservationStatus.CANCELLED
            group by p.id, p.name
            order by coalesce(sum(r.totalPrice), 0) desc, p.name
            """)
    List<ParkingRevenue> revenuePerParking();
}
