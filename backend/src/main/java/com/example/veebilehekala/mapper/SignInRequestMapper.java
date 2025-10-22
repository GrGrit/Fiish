package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.signIn.ProfileDto;
import com.example.veebilehekala.controller.signIn.SignInRequestResponseDto;
import com.example.veebilehekala.repository.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SignInRequestMapper {
    SignInRequestResponseDto mapToDto(Customer customer);

    ProfileDto mapToDtoProfile(Customer customer);
}
