package eCafe.API.customers.application.port.out;

import eCafe.API.customers.domain.model.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerRepository {
    Customer save(Customer customer);
    List<Customer> findAll();
    Optional<Customer> findById(Long id);
    void delete(Customer customer);
    boolean existsByCpf(String cpf);
    Optional<Customer> findByKeycloakUserId(String keycloakUserId);
}
