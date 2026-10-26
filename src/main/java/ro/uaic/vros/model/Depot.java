package ro.uaic.vros.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "depots")
public class Depot {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120, unique = true)
    private String name;
    /** WGS84 "latitude,longitude" string for this lab; spatial type can follow in a later lab. */
    @Column(nullable = false, length = 64)
    private String coordinates;
    @OneToMany(mappedBy = "depot", fetch = FetchType.LAZY)
    private Set<Vehicle> vehicles = new HashSet<>();

    protected Depot() {}
    public Depot(String name, String coordinates) {
        this.name = name;
        this.coordinates = coordinates;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCoordinates() { return coordinates; }
    public void setCoordinates(String coordinates) { this.coordinates = coordinates; }
    public Set<Vehicle> getVehicles() { return vehicles; }
}
