package eCafe.API.customers.adapter.out.persistence;

import eCafe.API.customers.domain.model.Customer;
import jakarta.annotation.Nonnull;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpringDataCustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer>findByKeycloakUserId(String keycloakUserId);
    boolean existsByCpf(String cpf);

}
