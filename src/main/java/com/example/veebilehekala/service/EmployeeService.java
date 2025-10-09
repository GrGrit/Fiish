package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.EmployeeResponseDto;
import com.example.veebilehekala.mapper.EmployeeMapper;
import com.example.veebilehekala.repository.Employee;
import com.example.veebilehekala.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeService(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }
    public EmployeeResponseDto getEmployee(Integer id) {
        Employee employee =  employeeRepository.findById(id).get();
        EmployeeResponseDto responseDto = employeeMapper.mapToDto(employee);
        return responseDto;
    }
}
