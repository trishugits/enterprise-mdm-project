package com.end.customer.controller;

import com.end.customer.dto.CreateCustomerRequest;
import com.end.customer.dto.CustomerResponse;
import com.end.customer.entity.CustomerStatus;
import com.end.customer.service.CustomerService;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {
    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;
    @MockitoBean
    CustomerService customerService;

    @Test
    void shouldCreateCustomer() throws Exception {
        CustomerResponse response = new CustomerResponse(
                UUID.randomUUID(),
                "John",
                "Smith",
                "john@gmail.com",
                "9876543210",
                CustomerStatus.ACTIVE
        );
        when(customerService.createCustomer(any())).thenReturn(response);
        CreateCustomerRequest request = new CreateCustomerRequest(
                "John",
                "Smith",
                "john@gmail.com",
                "9876543210",
                "Delhi"
        );
        mockMvc.perform(post("/customers")
                .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("john@gmail.com"));
    }
    @Test
    void shouldReturnCustomer() throws Exception {

        UUID id = UUID.randomUUID();

        CustomerResponse response = new CustomerResponse(
                id,
                "John",
                "Smith",
                "john@gmail.com",
                "9876543210",
                CustomerStatus.ACTIVE
        );

        when(customerService.getCustomer(id)).thenReturn(response);

        mockMvc.perform(get("/customers/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("John"));
    }

    @Test
    void shouldReturnAllCustomers() throws Exception {

        CustomerResponse response = new CustomerResponse(
                UUID.randomUUID(),
                "John",
                "Smith",
                "john@gmail.com",
                "9876543210",
                CustomerStatus.ACTIVE
        );
        Page<CustomerResponse> page = new PageImpl<>(List.of(response));

        when(customerService.getAllCustomers(any(Pageable.class)))
                .thenReturn(page);

        mockMvc.perform(get("/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void shouldDeleteCustomer() throws Exception {

        UUID id = UUID.randomUUID();

        doNothing().when(customerService).deleteCustomer(id);

        mockMvc.perform(delete("/customers/" + id))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturnValidationError() throws Exception {

        String json = """
                {
                    "firstName":"",
                    "lastName":"",
                    "email":"abc"
                }
                """;

        mockMvc.perform(post("/customers")
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(json))
                .andExpect(status().isBadRequest());
    }
}