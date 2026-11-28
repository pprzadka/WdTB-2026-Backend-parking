package pl.wsb.parking.parking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.parking.parking.entity.Amenity;

// bez własnych metod: dziedziczy findAll, findById, save
public interface AmenityRepository extends JpaRepository<Amenity, Long> {
}
