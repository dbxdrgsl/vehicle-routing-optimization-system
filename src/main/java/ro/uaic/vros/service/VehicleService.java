package ro.uaic.vros.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.uaic.vros.model.Depot;
import ro.uaic.vros.model.Driver;
import ro.uaic.vros.model.Vehicle;
import ro.uaic.vros.repository.VehicleRepository;

/** LAB4: Enforces vehicle rules and coordinates vehicle/depot/driver repositories. */
@Service
@Transactional(readOnly = true)
public class VehicleService {
    private final VehicleRepository repository;
    private final DepotService depots;
    private final DriverService drivers;

    public VehicleService(VehicleRepository repository, DepotService depots, DriverService drivers) {
        this.repository = repository;
        this.depots = depots;
        this.drivers = drivers;
    }

    public List<Vehicle> findAll() { return repository.findAll(); }
    public Optional<Vehicle> findByName(String name) { return repository.findByNameIgnoreCase(name); }
    public Vehicle require(Long id) { return repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Unknown vehicle: " + id)); }
    public List<Vehicle> availableAtDepot(Long depotId) {
        return repository.findByAvailableTrueAndDepotId(depotId);
    }
    @Transactional
    public Vehicle create(String name, int capacity, Long depotId, Long driverId) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        Depot depot = depots.require(depotId);
        Driver driver = null;
        if (driverId != null) {
            // LAB4: Friendly early rejection; the UNIQUE database constraint is the final guarantee.
            if (repository.existsByDriverId(driverId)) {
                throw new IllegalArgumentException("Driver already assigned to a vehicle: " + driverId);
            }
            driver = drivers.require(driverId);
        }
        return repository.save(new Vehicle(name, capacity, depot, driver));
    }
    @Transactional
    // LAB4: Bulk JPQL returns updated-row count; zero indicates a missing vehicle.
    public void setAvailability(Long vehicleId, boolean available) {
        if (repository.updateAvailability(vehicleId, available) != 1) {
            throw new IllegalArgumentException("Unknown vehicle: " + vehicleId);
        }
    }
    public long count() { return repository.count(); }
}
