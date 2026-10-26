package ro.uaic.vros.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import ro.uaic.vros.model.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    // HOMEWORK: Spring Data derived query.
    List<Vehicle> findByAvailableTrueAndDepotId(Long depotId);
    Optional<Vehicle> findByNameIgnoreCase(String name);
    boolean existsByDriverId(Long driverId);

    // HOMEWORK: Transactional modifying JPQL query (bulk update).
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query("update Vehicle v set v.available = :available where v.id = :vehicleId")
    int updateAvailability(@Param("vehicleId") Long vehicleId, @Param("available") boolean available);
}
