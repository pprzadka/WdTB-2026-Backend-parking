package pl.wsb.parking.reservation.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.parking.reservation.application.ReservationService;
import pl.wsb.parking.reservation.dto.NewReservationRequestDTO;
import pl.wsb.parking.reservation.dto.ReservationResponseDTO;

import java.net.URI;
import java.util.List;

/** LAB 05 (osoba 1): REST API rezerwacji. Cienki kontroler: odczyt żądania → serwis → DTO. */
@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    // GET /api/reservations: lista (200)
    @GetMapping
    public List<ReservationResponseDTO> all() {
        return service.all();
    }

    // POST /api/reservations: dodanie; złe dane → 400 (@Valid), sukces → 201 z nagłówkiem Location
    @PostMapping
    public ResponseEntity<ReservationResponseDTO> book(@Valid @RequestBody NewReservationRequestDTO request) {
        ReservationResponseDTO saved = service.book(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
