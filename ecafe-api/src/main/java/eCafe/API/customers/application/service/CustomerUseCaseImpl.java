package eCafe.API.customers.application.service;

import eCafe.API.common.constants.ExceptionMessages;
import eCafe.API.common.constants.LogMessages;
import eCafe.API.common.exception.ResourceNotFoundException;
import eCafe.API.customers.application.dto.CustomerRequest;
import eCafe.API.customers.application.dto.CustomerResponse;
import eCafe.API.customers.application.dto.CustomerUpdateRequest;
import eCafe.API.customers.application.port.in.CustomerUseCase;
import eCafe.API.customers.application.port.out.CustomerRepository;
import eCafe.API.customers.application.port.out.KeycloakPort;
import eCafe.API.customers.domain.model.Customer;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerUseCaseImpl implements CustomerUseCase {
    private final CustomerRepository customerRepository;
    private final KeycloakPort keycloakPort;

    @Override
    public CustomerResponse create(CustomerRequest request) {
        log.info(LogMessages.CUSTOMER_CREATE_START, request.name());
        String keycloakUserId = keycloakPort.createUser(request.name(), request.email(), request.password());
        Customer customer = Customer.builder()
                .name(request.name())
                .email(request.email())
                .createdAt(LocalDate.now())
                .active(true)
                .keycloakUserId(keycloakUserId)
                .build();
        Customer savedCustomer = customerRepository.save(customer);
        log.info(LogMessages.CUSTOMER_CREATE_SUCCESS, savedCustomer.getId());
        return toResponse(savedCustomer);
    }

    @Override
    public CustomerResponse update(Long id, CustomerUpdateRequest request) {
        log.info(LogMessages.SEARCHING_CUSTOMER_FOR_UPDATE, id);
        Customer customer = findById(id);
        customer.setName(request.name());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());
        customer.setCpf(request.cpf());
        customer.setBirthDate(request.birth_date());
        customer.setUpdateAt(LocalDate.now());
        if (request.active() != null) {
            customer.setActive(request.active());
        }
        return toResponse(customerRepository.save(customer));
    }

    @Override
    public List<CustomerResponse> findAll() {
        return customerRepository.findAll().stream()
                .map(this::toResponse)
                .sorted(Comparator.comparing(CustomerResponse::id))
                .toList();
    }

    @Override
    public CustomerResponse findCustomerById(Long id) {
        log.info(LogMessages.CUSTOMER_FOUND_BY_ID, id);
        return toResponse(findById(id));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        log.info(LogMessages.CUSTOMER_DELETE_BY_ID, id);
        customerRepository.delete(findById(id));
        log.info(LogMessages.CUSTOMER_DELETED_BY_ID, id);
    }

    @Override
    public CustomerResponse findCurrentCustomer(Authentication authentication) {
        return customerRepository.findByKeycloakUserId(authentication.getName())
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(ExceptionMessages.CUSTOMER_NOT_FOUND));
    }

    private Customer findById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ExceptionMessages.CUSTOMER_NOT_FOUND + id));
    }

    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getName(), customer.getEmail(),
                customer.getPhone(), customer.getCreatedAt(), customer.getCpf(), customer.getBirthDate(),
                customer.isActive());
    }
}