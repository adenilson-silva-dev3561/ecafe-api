package eCafe.API.customers.adapter.out.persistence;

import eCafe.API.customers.application.port.out.CustomerRepository;
import eCafe.API.customers.domain.model.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CustomerPersistenceAdapter implements CustomerRepository {
    private final SpringDataCustomerRepository repository;
    public Customer save(Customer customer) { return repository.save(customer); }
    public List<Customer> findAll() { return repository.findAll(); }
    public Optional<Customer> findById(Long id) { return repository.findById(id); }
    public void delete(Customer customer) { repository.delete(customer); }
    public boolean existsByCpf(String cpf) { return repository.existsByCpf(cpf); }
    public Optional<Customer> findByKeycloakUserId(String keycloakUserId) { return repository.findByKeycloakUserId(keycloakUserId); }
}
