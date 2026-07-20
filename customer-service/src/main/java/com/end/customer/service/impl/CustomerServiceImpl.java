package com.end.customer.service.impl;

import com.end.commonlibrary.exception.DuplicateResourceException;
import com.end.commonlibrary.exception.ResourceNotFoundException;
import com.end.customer.dto.CreateCustomerRequest;
import com.end.customer.dto.CustomerResponse;
import com.end.customer.dto.UpdateCustomerRequest;
import com.end.customer.entity.Customer;
import com.end.customer.entity.CustomerStatus;
import com.end.customer.mapper.CustomerMapper;
import com.end.customer.repository.CustomerRepository;
import com.end.customer.service.CustomerService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    public CustomerServiceImpl(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @Override
    @Transactional
    public CustomerResponse createCustomer(CreateCustomerRequest request) {
        logger.info("Creating customer with email {}", request.email());
        if(customerRepository.existsByEmail(request.email())){
            logger.warn("Customer with email {} already exists", request.email());
            throw new DuplicateResourceException("Customer ", "email", request.email());
        }
        if (customerRepository.existsByPhone(request.phone())) {
            logger.warn("Customer with phone {} already exists", request.phone());
            throw new DuplicateResourceException("Customer", "phone", request.phone());
        }
        Customer customer = customerMapper.toEntity(request);
        customer.setStatus(CustomerStatus.ACTIVE);
        Customer savedCustomer = customerRepository.save(customer);
        logger.info("Saving customer with email {}", request.email());
        return customerMapper.toResponse(savedCustomer);
    }

    @Override
    public CustomerResponse getCustomer(UUID id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("customer", id));
        return customerMapper.toResponse(customer);
    }

    @Override
    public CustomerResponse updateResponse(UUID id, UpdateCustomerRequest request) {
        return null;
    }

    @Override

    public Page<CustomerResponse> getAllCustomers(Pageable pageable) {
        return customerRepository.findAll(pageable).map(customerMapper::toResponse);

    }

    @Override
    public void deleteCustomer(UUID id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer", id));
        customerRepository.delete(customer);
    }
}
