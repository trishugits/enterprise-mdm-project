package com.end.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdateCustomerRequest(
        @Size(max = 100)
        String firstName,
        @Size(max = 100)
        String lastName,
        @Email
        String email,
        @Pattern(regexp = "[0-9]{10}")
        String phone,
        String address
) {
}
