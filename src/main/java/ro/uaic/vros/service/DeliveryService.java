package ro.uaic.vros.service;

import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.uaic.vros.model.Delivery;
import ro.uaic.vros.repository.DeliveryRepository;

/** LAB4: Resolves customer FK and validates demand before persisting deliveries. */
@Service
@Transactional(readOnly = true)
public class DeliveryService {
    private final DeliveryRepository repository;
    private final CustomerService customers;

    public DeliveryService(DeliveryRepository repository, CustomerService customers) {
        this.repository = repository;
        this.customers = customers;
    }
    public List<Delivery> findAll() { return repository.findAll(); }
    public Delivery require(Long id) { return repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Unknown delivery: " + id)); }
    public List<Delivery> byCustomer(Long customerId) { return repository.findByCustomerId(customerId); }
    public List<Delivery> demandAtLeast(Long customerId, int minimumQuantity) {
        if (minimumQuantity <= 0) throw new IllegalArgumentException("Minimum quantity must be positive");
        return repository.findDemandForCustomer(customerId, minimumQuantity);
    }
    // LAB4: A write transaction spans customer validation and repository.save().
    @Transactional
    public Delivery create(Long customerId, int quantity, String notes) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        return repository.save(new Delivery(customers.require(customerId), quantity, notes, Instant.now()));
    }
    public long count() { return repository.count(); }
}
