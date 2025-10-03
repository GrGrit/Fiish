package com.example.veebilehekala.controller;

import com.example.veebilehekala.repository.Customer;
import com.example.veebilehekala.service.SignupService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
public class SignupController {

    private final SignupService signupService;

    @PostMapping("signin")
    public String addCustomer(@RequestParam CustomerDto customerDto) {
        Customer customer = new Customer();
        customer.setName(customerDto.getName());
        customer.setPassword(customerDto.getPassword());
        signupService.addCustomer(customer);
        return "MAYBE";
    }
}
