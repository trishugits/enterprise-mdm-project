package com.end.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record CreateCustomerRequest(
        @NotBlank(message = "First name is required")
        String firstName,
        @NotBlank(message = "Last name is required")
        String lastName,
        @Email(message = "invalid Email")
        String email,
        @Pattern(regexp = "^[0-9]{10}",message = "Phone is required")
        String phone,
        @NotBlank(message = "Address is required")
        String address
) {}
