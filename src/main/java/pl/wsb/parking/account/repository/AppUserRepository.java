package pl.wsb.parking.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.parking.account.entity.AppUser;

// bez własnych metod: dziedziczy findAll, findById, save
public interface AppUserRepository extends JpaRepository<AppUser, Long> {
}
