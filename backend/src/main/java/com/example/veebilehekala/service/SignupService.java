package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.signIn.SignInRequestDto;
import com.example.veebilehekala.controller.signIn.SignInRequestResponseDto;
import com.example.veebilehekala.mapper.SignInRequestMapper;
import com.example.veebilehekala.repository.Customer;
import com.example.veebilehekala.repository.SignInRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SignupService {

    private final SignInRepository customerRepository;
    private final SignInRequestMapper signInRequestMapper;

    public SignInRequestResponseDto addCustomer(SignInRequestDto customerDto) {
        Customer customer = new Customer();
        customer.setPassword(customerDto.getPassword());
        customer.setName(customerDto.getName());
        customerRepository.save(customer);
        return signInRequestMapper.mapToDto(customer);
    }

    public List<SignInRequestResponseDto> getCustomers() {
        return signInRequestMapper.mapToDto(customerRepository.findAll());
    }
}
