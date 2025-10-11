package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.signIn.LoginRequestDto;
import com.example.veebilehekala.controller.signIn.SignInRequestDto;
import com.example.veebilehekala.controller.signIn.SignInRequestResponseDto;
import com.example.veebilehekala.mapper.SignInRequestMapper;
import com.example.veebilehekala.repository.Customer;
import com.example.veebilehekala.repository.SignInRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SignupService {

    private final SignInRepository customerRepository;
    private final SignInRequestMapper signInRequestMapper;

    public SignInRequestResponseDto addCustomer(SignInRequestDto signInRequestDto) {
        Customer customer = new Customer();
        customer.setPassword(signInRequestDto.getPassword());
        customer.setEmail(signInRequestDto.getEmail());
        customer.setUsername(signInRequestDto.getUsername());
        customer.setName(signInRequestDto.getName());
        customerRepository.save(customer);
        return signInRequestMapper.mapToDto(customer);
    }

    public SignInRequestResponseDto checkLogin(LoginRequestDto loginRequestDto) {
        Optional<Customer> customer = customerRepository.findByUsernameIgnoreCase(loginRequestDto.getUsername());
        if (customer.isPresent() && customer.get().getPassword().equals(loginRequestDto.getPassword())) {
            return signInRequestMapper.mapToDto(customer.get());
        } else {
            throw new RuntimeException("Invalid username or password");
        }
    }
}
