package com.example.veebilehekala.controller;

import com.example.veebilehekala.repository.Employee;
import com.example.veebilehekala.repository.EmployeeRepository;
import com.example.veebilehekala.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
public class HelloController {

    private final EmployeeService employeeService;


    @GetMapping("employees/{id}")    //http://localhost:8080
    public EmployeeResponseDto hello(@PathVariable Integer id) {
        return employeeService.getEmployee(id);
    }

    @GetMapping("users/{userId}")
    public String hello3(@PathVariable Long userId, @RequestParam(required = false) Long test) {
        return "Hello user: " + userId + " Test value: " + test;
    }

    @DeleteMapping("books/{id}")
    public void delete(@PathVariable Integer id) {
        employeeService.deleteEmployee(id);
    }


    @GetMapping("books")
    public List<EmployeeResponseDto> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // Add employee
    @PostMapping("books")
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponseDto addEmployee(@RequestBody UserDto user) {
        return employeeService.createEmployee(user);
    }


}