package com.end.customer.repository;

import com.end.customer.entity.Customer;
import com.end.customer.entity.CustomerStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class CustomerRepositoryTest {
    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void shouldSaveCustomer() {

        Customer customer = Customer.builder()
                .firstName("John")
                .lastName("Smith")
                .email("john@gmail.com")
                .phone("9876543210")
                .status(CustomerStatus.ACTIVE)
                .build();

        Customer saved = customerRepository.save(customer);

        assertNotNull(saved.getId());
    }

    @Test
    void shouldFindCustomerByEmail() {

        Customer customer = Customer.builder()
                .firstName("John")
                .lastName("Smith")
                .email("john@gmail.com")
                .phone("9876543210")
                .status(CustomerStatus.ACTIVE)
                .build();

        customerRepository.save(customer);

        assertTrue(customerRepository.existsByEmail("john@gmail.com"));
    }

    @Test
    void shouldFindCustomerByPhone() {

        Customer customer = Customer.builder()
                .firstName("John")
                .lastName("Smith")
                .email("john@gmail.com")
                .phone("9876543210")
                .status(CustomerStatus.ACTIVE)
                .build();

        customerRepository.save(customer);

        assertTrue(customerRepository.existsByPhone("9876543210"));
    }

}