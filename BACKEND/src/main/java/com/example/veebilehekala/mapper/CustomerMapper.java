package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.CustomerResponseDto;
import com.example.veebilehekala.repository.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CustomerMapper {
    CustomerResponseDto mapToDto(Customer customer);
    List<CustomerResponseDto> mapToDto(List<Customer> customers);
}
