package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.EmployeeResponseDto;
import com.example.veebilehekala.mapper.EmployeeMapper;
import com.example.veebilehekala.repository.Employee;
import com.example.veebilehekala.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeResponseDto getEmployee(Integer id) {
        Employee employee = employeeRepository.findById(id).get();
        return employeeMapper.mapToDto(employee);
    }
}
