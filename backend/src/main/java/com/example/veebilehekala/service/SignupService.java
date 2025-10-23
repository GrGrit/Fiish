package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.signIn.LoginRequestDto;
import com.example.veebilehekala.controller.signIn.ProfileDto;
import com.example.veebilehekala.controller.signIn.SignInRequestDto;
import com.example.veebilehekala.controller.signIn.SignInRequestResponseDto;
import com.example.veebilehekala.mapper.CustomerMapper;
import com.example.veebilehekala.mapper.SignInRequestMapper;
import com.example.veebilehekala.repository.Customer;
import com.example.veebilehekala.repository.SignInRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class SignupService {

    private final SignInRepository customerRepository;
    private final SignInRequestMapper signInRequestMapper;
    private final CustomerMapper customerMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public SignInRequestResponseDto addCustomer(SignInRequestDto signInRequestDto) {
        Customer customer = customerMapper.mapToCustomer(signInRequestDto);
        customer.setPassword(passwordEncoder.encode(signInRequestDto.getPassword()));
        customerRepository.save(customer);

        String token = jwtTokenService.generateToken(customer);

        return new SignInRequestResponseDto(token);
    }

    public SignInRequestResponseDto checkLogin(LoginRequestDto loginRequestDto) {
        Customer customer = customerRepository.findByUsernameIgnoreCase(loginRequestDto.getUsername()).orElseThrow( () -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(loginRequestDto.getPassword(), customer.getPassword())) {
            throw new RuntimeException("Invalid passowrd");
        }

        String token = jwtTokenService.generateToken(customer);
        return new SignInRequestResponseDto(token);
    }

    public ProfileDto getCurrentUser(String username) {
        Customer customer = customerRepository.findByUsernameIgnoreCase(username).get();

        return signInRequestMapper.mapToDtoProfile(customer);
    }

}
