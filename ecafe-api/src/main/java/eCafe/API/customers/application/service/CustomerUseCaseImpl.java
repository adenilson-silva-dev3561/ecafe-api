package eCafe.API.customers.application.service;

import eCafe.API.common.constants.ExceptionMessages;
import eCafe.API.common.constants.LogMessages;
import eCafe.API.common.exception.ResourceNotFoundException;
import eCafe.API.customers.application.dto.CustomerRequest;
import eCafe.API.customers.application.dto.CustomerResponse;
import eCafe.API.customers.application.dto.CustomerUpdateRequest;
import eCafe.API.customers.domain.model.Customer;
import eCafe.API.customers.application.port.out.CustomerRepository;
import eCafe.API.customers.application.port.in.CustomerUseCase;
import eCafe.API.customers.application.port.out.KeycloakService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class CustomerUseCaseImpl implements CustomerUseCase {

    private final CustomerRepository customerRepository;
    private final KeycloakService keycloakService;

    @Override
    public CustomerResponse create(CustomerRequest request) {

        log.info(LogMessages.CUSTOMER_CREATE_START, request.name());

        String keycloakUserId = keycloakService.createUser(
                request.name(),
                request.email(),
                request.password()
        );

        Customer customer = Customer.builder()
                .name(request.name())
                .email(request.email())
                .createdAt(LocalDate.now())
                .updateAt(LocalDate.now())
                .active(true)
                .keycloakUserId(keycloakUserId)
                .build();

        Customer customerSaved = customerRepository.save(customer);

        log.info(LogMessages.CUSTOMER_CREATE_SUCCESS, customerSaved.getId());

        return toDto(customerSaved);
    }

    @Override
    public CustomerResponse update(Long id, CustomerUpdateRequest request) {

        log.info(LogMessages.SEARCHING_CUSTOMER_FOR_UPDATE, id);

        Customer customer = findByCustomer(id);

        log.info(LogMessages.UPDATING_CUSTOMER, id);

        customer.setName(request.name());
        customer.setEmail(request.email());
        customer.setUpdateAt(LocalDate.now());
        customer.setPhone(request.phone());
        customer.setBirthDate(request.birth_date());
        customer.setCpf(request.cpf());

        Customer customerUpdated = customerRepository.save(customer);

        log.info(LogMessages.CUSTOMER_FOUND_FOR_UPDATE, id);

        return toDto(customerUpdated);
    }

    public List<CustomerResponse> findAll(){

        return  customerRepository.findAll().stream().map(this::toDto).sorted(Comparator.comparing(CustomerResponse::id)).toList();

    }

    public CustomerResponse findCustomerById(Long id){
        log.info(LogMessages.CUSTOMER_FOUND_BY_ID, id);

        Customer customer = findByCustomer(id);

        return toDto(customer);
    }

    @Transactional
    @Override
    public void deleteById(Long id){
        log.info(LogMessages.CUSTOMER_DELETE_BY_ID, id);

        Customer customer = findByCustomer(id);

        customerRepository.delete(customer);
        log.info(LogMessages.CUSTOMER_DELETED_BY_ID , id);


    }

    @Override
    public CustomerResponse findCurrentCustomer(Authentication authentication){
        String keycloakUserId = authentication.getName();

        Customer customer = customerRepository.findByKeycloakUserId(keycloakUserId).orElseThrow(()-> new ResourceNotFoundException(ExceptionMessages.CUSTOMER_NOT_FOUND));

        return toDto(customer);

    }
    private Customer findByCustomer(Long id) {

        return customerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(ExceptionMessages.CUSTOMER_NOT_FOUND + id));

    }

    private CustomerResponse toDto(Customer dto) {
        return new CustomerResponse(
                dto.getId(),
                dto.getName(),
                dto.getEmail(),
                dto.getPhone(),
                dto.getCreatedAt(),
                dto.getCpf(),
                dto.getBirthDate(),
                dto.isActive()
        );
    }
}
