package com.end.customer.service;

import com.end.customer.dto.CreateCustomerRequest;
import com.end.customer.dto.CustomerResponse;
import com.end.customer.dto.UpdateCustomerRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    CustomerResponse createCustomer(CreateCustomerRequest request);
    CustomerResponse getCustomer(UUID id);
    Page<CustomerResponse> getAllCustomers(Pageable pageable);
    CustomerResponse updateResponse(UUID id, UpdateCustomerRequest request);
    void deleteCustomer(UUID id);
}
