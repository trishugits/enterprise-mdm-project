package com.end.customer.service;

import com.end.customer.dto.CreateCustomerRequest;
import com.end.customer.dto.CustomerResponse;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    CustomerResponse createCustomer(CreateCustomerRequest request);
    CustomerResponse getCustomer(UUID id);
    List<CustomerResponse> getAllCustomers();
//    CustomerResponse updateResponse(UUID id, UpdateCustomerRequest request);
    void deleteCustomer(UUID id);
}
