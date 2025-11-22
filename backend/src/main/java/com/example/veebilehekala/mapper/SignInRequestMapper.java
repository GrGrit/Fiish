package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.signin.ProfileResponseDto;
import com.example.veebilehekala.controller.signin.SignInRequestResponseDto;
import com.example.veebilehekala.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SignInRequestMapper {
    SignInRequestResponseDto mapToDto(Customer customer);

    ProfileResponseDto mapToDtoProfile(Customer customer);
}
