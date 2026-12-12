package pl.wsb.parking.parking.dto;

import pl.wsb.parking.parking.entity.Address;
import pl.wsb.parking.parking.entity.Amenity;
import pl.wsb.parking.parking.entity.Parking;

import java.math.BigDecimal;
import java.util.List;

/** LAB 05: parking tak, jak widzi go klient API (zamiast encji Parking). Adres spłaszczony do jednego napisu. */
public class ParkingResponseDTO {

    private final Long id;
    private final String name;
    private final Integer capacity;
    private final BigDecimal hourlyRate;
    private final Boolean open;
    private final String address;
    private final List<String> amenities;

    public ParkingResponseDTO(Long id, String name, Integer capacity, BigDecimal hourlyRate, Boolean open,
                              String address, List<String> amenities) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.hourlyRate = hourlyRate;
        this.open = open;
        this.address = address;
        this.amenities = amenities;
    }

    // mapowanie encja → DTO; wołane w serwisie (wewnątrz transakcji, bo amenities ładują się leniwie)
    public static ParkingResponseDTO from(Parking p) {
        Address a = p.getAddress();
        String address = a == null ? null : a.getStreet() + ", " + a.getPostalCode() + " " + a.getCity();
        List<String> amenities = p.getAmenities().stream().map(Amenity::getName).sorted().toList();
        return new ParkingResponseDTO(p.getId(), p.getName(), p.getCapacity(), p.getHourlyRate(), p.getIsOpen(),
                address, amenities);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getCapacity() { return capacity; }
    public BigDecimal getHourlyRate() { return hourlyRate; }
    public Boolean getOpen() { return open; }
    public String getAddress() { return address; }
    public List<String> getAmenities() { return amenities; }
}
