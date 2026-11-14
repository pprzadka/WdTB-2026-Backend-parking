package pl.wsb.parking.parking.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

/** LAB 03: udogodnienie parkingu (ładowarka EV, monitoring, zadaszenie…). */
@Entity
@Table(name = "amenity")
public class Amenity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @Column(length = 200)
    private String description;

    @Column(name = "extra_fee", nullable = false, precision = 10, scale = 2)
    private BigDecimal extraFee;

    @Column(name = "is_available", nullable = false)
    private Boolean isAvailable;

    public Amenity() {}

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getExtraFee() { return extraFee; }
    public void setExtraFee(BigDecimal extraFee) { this.extraFee = extraFee; }
    public Boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(Boolean available) { isAvailable = available; }
}
