package pl.wsb.parking.parking.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.parking.parking.application.ParkingService;
import pl.wsb.parking.parking.dto.NewParkingRequestDTO;
import pl.wsb.parking.parking.dto.ParkingResponseDTO;
import pl.wsb.parking.parking.dto.ParkingRevenueResponseDTO;

import java.net.URI;
import java.util.List;

/** LAB 05: REST API parkingów. */
@RestController
@RequestMapping("/api/parkings")
public class ParkingController {

    private final ParkingService service;

    public ParkingController(ParkingService service) {
        this.service = service;
    }

    // GET /api/parkings/revenue: raport P3 (liczba rezerwacji i przychód na parking)
    @GetMapping("/revenue")
    public List<ParkingRevenueResponseDTO> revenue() {
        return service.revenue();
    }

    // GET /api/parkings/1: jeden element; nieistniejące id → 404 (ApiErrors)
    @GetMapping("/{id}")
    public ParkingResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // POST /api/parkings: dodanie; złe dane → 400, ta sama nazwa → 409, sukces → 201
    @PostMapping
    public ResponseEntity<ParkingResponseDTO> add(@Valid @RequestBody NewParkingRequestDTO request) {
        ParkingResponseDTO saved = service.add(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
