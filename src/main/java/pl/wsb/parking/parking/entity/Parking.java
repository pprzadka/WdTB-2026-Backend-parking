package pl.wsb.parking.parking.entity;

import jakarta.persistence.*;
import pl.wsb.parking.reservation.entity.Reservation;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "parking")
public class Parking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer capacity;

    @Column(name = "hourly_rate", nullable = false, precision = 10, scale = 2)
    private BigDecimal hourlyRate;

    @Column(name = "is_open", nullable = false)
    private Boolean isOpen;

    @Embedded
    private Address address;

    // LAB 03: wiele-do-wielu, parking ma wiele udogodnień, udogodnienie jest na wielu parkingach
    @ManyToMany
    @JoinTable(name = "parking_amenity",
            joinColumns = @JoinColumn(name = "parking_id"),
            inverseJoinColumns = @JoinColumn(name = "amenity_id"))
    private Set<Amenity> amenities = new HashSet<>();

    // LAB 03: strona odwrotna relacji Reservation.parking
    @OneToMany(mappedBy = "parking")
    private List<Reservation> reservations = new ArrayList<>();

    public Parking() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public BigDecimal getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(BigDecimal hourlyRate) { this.hourlyRate = hourlyRate; }
    public Boolean getIsOpen() { return isOpen; }
    public void setIsOpen(Boolean open) { isOpen = open; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public Set<Amenity> getAmenities() { return amenities; }
    public List<Reservation> getReservations() { return reservations; }
}
