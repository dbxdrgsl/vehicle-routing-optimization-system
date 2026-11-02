package ro.uaic.vros.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.uaic.vros.model.Customer;
import ro.uaic.vros.repository.CustomerRepository;

/** LAB4: Transactional customer use cases; persistence stays in CustomerRepository. */
@Service
@Transactional(readOnly = true)
public class CustomerService {
    private final CustomerRepository repository;
    public CustomerService(CustomerRepository repository) { this.repository = repository; }
    public List<Customer> findAll() { return repository.findAll(); }
    public Optional<Customer> findByEmail(String email) { return repository.findByEmailIgnoreCase(email); }
    public Customer require(Long id) { return repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Unknown customer: " + id)); }
    // LAB4: Override class-level read-only for the database-writing operation.
    @Transactional
    public Customer create(String name, String email, String phone, String address, String coordinates) {
        return repository.save(new Customer(name, email, phone, address, coordinates));
    }
    public long count() { return repository.count(); }
}
