package com.example.veebilehekala.mapper;

import com.example.veebilehekala.controller.EmployeeResponseDto;
import com.example.veebilehekala.repository.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmployeeMapper {
    @Mapping(source = "name", target = "firstName")
    EmployeeResponseDto mapToDto(Employee employee);
}
