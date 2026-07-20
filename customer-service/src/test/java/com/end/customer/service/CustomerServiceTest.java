package com.end.customer.service;

import com.end.commonlibrary.exception.DuplicateResourceException;
import com.end.commonlibrary.exception.ResourceNotFoundException;
import com.end.customer.dto.CreateCustomerRequest;
import com.end.customer.dto.CustomerResponse;
import com.end.customer.entity.Customer;
import com.end.customer.entity.CustomerStatus;
import com.end.customer.mapper.CustomerMapper;
import com.end.customer.repository.CustomerRepository;
import com.end.customer.service.impl.CustomerServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {
    @Mock
    private CustomerRepository customerRepository;
    @InjectMocks
    private CustomerServiceImpl customerService;
    @Mock
    private CustomerMapper customerMapper;

    private CreateCustomerRequest request;
    private Customer customer;
    private CustomerResponse response;

    @BeforeEach
    void setUp() {
        UUID id = UUID.randomUUID();
        request = new CreateCustomerRequest(
                "John",
                "Smith",
                "john@gmail.com",
                "9876543210",
                "Delhi"
        );

        customer = Customer.builder()
                .id(id)
                .firstName("John")
                .lastName("Smith")
                .email("john@gmail.com")
                .phone("9876543210")
                .status(CustomerStatus.ACTIVE)
                .build();

        response = new CustomerResponse(
                id,
                "John",
                "Smith",
                "john@gmail.com",
                "9876543210",
                CustomerStatus.ACTIVE
        );
    }

    @Test
    void shouldCreateCustomer() {
        when(customerRepository.existsByEmail(request.email())).thenReturn(false);
        when(customerRepository.existsByPhone(request.phone())).thenReturn(false);
        when(customerMapper.toEntity(request)).thenReturn(customer);
        when(customerRepository.save(any(Customer.class))).thenReturn(customer);
        when(customerMapper.toResponse(customer)).thenReturn(response);

        CustomerResponse result = customerService.createCustomer(request);
        assertNotNull(result);
        assertEquals(request.email(), result.email());
        verify(customerRepository).save(any(Customer.class));
    }

    @Test
    void shouldThrowDuplicateEmailException() {
        when(customerRepository.existsByEmail(request.email())).thenReturn(true);
        assertThrows(
                DuplicateResourceException.class, () -> customerService.createCustomer(request)
        );
        verify(customerRepository, never()).save(any());
    }

    @Test
    void shouldReturnCustomerById(){
        when(customerRepository.findById(customer.getId())).thenReturn(Optional.of(customer));
        when(customerMapper.toResponse(customer)).thenReturn(response);
        CustomerResponse result = customerService.getCustomer(customer.getId());
        assertEquals(result.id(), customer.getId());
    }

    @Test
    void shouldThrowCustomerNotFoundException() {

        UUID id = UUID.randomUUID();
        when(customerRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> customerService.getCustomer(id)
        );
    }

    @Test
    void shouldReturnAllCustomers() {
        Page<Customer> page = new PageImpl<>(List.of(customer));
        when(customerRepository.findAll(any(Pageable.class))).thenReturn(page);
        when(customerMapper.toResponse(customer)).thenReturn(response);
        Page<CustomerResponse> result = customerService.getAllCustomers(Pageable.unpaged());
        assertEquals(1, result.getTotalPages());
    }

    @Test
    void shouldDeleteCustomer() {

        when(customerRepository.findById(customer.getId())).thenReturn(Optional.of(customer));
        customerService.deleteCustomer(customer.getId());
        verify(customerRepository).delete(customer);
    }

    @Test
    void shouldThrowExceptionWhileDeletingUnknownCustomer() {
        UUID id = UUID.randomUUID();
        when(customerRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(
                ResourceNotFoundException.class,
                () -> customerService.deleteCustomer(id)
        );
    }

}