package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.SignInRequestResponseDto;
import com.example.veebilehekala.repository.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SignInRequestMapper {
    SignInRequestResponseDto mapToDto(Customer customer);
    List<SignInRequestResponseDto> mapToDto(List<Customer> customers);
}
