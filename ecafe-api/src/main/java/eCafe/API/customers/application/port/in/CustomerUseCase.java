package eCafe.API.customers.application.port.in;

import eCafe.API.customers.application.dto.CustomerRequest;
import eCafe.API.customers.application.dto.CustomerResponse;
import eCafe.API.customers.application.dto.CustomerUpdateRequest;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface CustomerUseCase {

    CustomerResponse create(CustomerRequest request);

    CustomerResponse update(Long id, CustomerUpdateRequest request);

    CustomerResponse findCustomerById(Long id);

    List<CustomerResponse> findAll();

    void deleteById(Long id);

    CustomerResponse findCurrentCustomer(Authentication authentication);
}
