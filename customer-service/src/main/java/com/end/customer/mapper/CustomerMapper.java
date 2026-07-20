package com.end.customer.mapper;

import com.end.customer.dto.CreateCustomerRequest;
import com.end.customer.dto.CustomerResponse;
import com.end.customer.entity.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    Customer toEntity(CreateCustomerRequest createCustomerRequest);
    CustomerResponse toResponse(Customer customer);
}
