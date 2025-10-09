package com.example.veebilehekala.controller;

import com.example.veebilehekala.mapper.SignInRequestMapper;
import com.example.veebilehekala.repository.Customer;
import com.example.veebilehekala.service.SignupService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
public class SignupController {

    private final SignupService signupService;
    private static final Logger log = LoggerFactory.getLogger(SignupController.class);

    @PostMapping("signin")
    public SignInRequestResponseDto addCustomer(@RequestBody SignInRequestDto customerDto) {
        log.info(customerDto.getName());
        return signupService.addCustomer(customerDto);
    }

    @GetMapping("signin")
    public List<SignInRequestResponseDto> getAllCustomers() {
        return signupService.getCustomers();
    }
}
