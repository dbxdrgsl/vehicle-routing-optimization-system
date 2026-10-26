package ro.uaic.vros.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.uaic.vros.model.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    List<Delivery> findByCustomerId(Long customerId);

    // HOMEWORK: explicitly specified JPQL query.
    @Query("select d from Delivery d where d.customer.id = :customerId and d.quantity >= :minimumQuantity order by d.registeredAt desc")
    List<Delivery> findDemandForCustomer(
            @Param("customerId") Long customerId,
            @Param("minimumQuantity") int minimumQuantity);
}
