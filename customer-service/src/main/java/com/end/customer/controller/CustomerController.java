package com.end.customer.controller;

import com.end.commonlibrary.response.ApiResponse;
import com.end.customer.dto.CreateCustomerRequest;
import com.end.customer.dto.CustomerResponse;
import com.end.customer.entity.Customer;
import com.end.customer.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(@Valid @RequestBody CreateCustomerRequest createCustomerRequest) {
        CustomerResponse customerResponse = customerService.createCustomer(createCustomerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success("Customer created successfully", customerResponse)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomer(@PathVariable UUID id) {
        CustomerResponse customerResponse = customerService.getCustomer(id);
        return ResponseEntity.ok().body(
                ApiResponse.success("Customer fetched successfully", customerResponse)
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CustomerResponse>>> getAllCustomers(Pageable pageable) {

        return  ResponseEntity.ok().body(
                ApiResponse.success("Customer fetched successfully", customerService.getAllCustomers(pageable))
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> deleteCustomer(@PathVariable UUID id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.ok().body(ApiResponse.success("Customer deleted successfully"));
    }

}
