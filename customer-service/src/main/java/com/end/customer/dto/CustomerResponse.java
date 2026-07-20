package com.end.customer.dto;

import com.end.customer.entity.CustomerStatus;

import java.util.UUID;

public record CustomerResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String phone,
        CustomerStatus status
) {
}
