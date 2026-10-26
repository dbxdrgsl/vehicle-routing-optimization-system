package ro.uaic.vros.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import ro.uaic.vros.model.Depot;
public interface DepotRepository extends JpaRepository<Depot, Long> {
    Optional<Depot> findByNameIgnoreCase(String name);
}
