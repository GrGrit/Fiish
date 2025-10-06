package com.example.veebilehekala.service;

import com.example.veebilehekala.controller.CustomerDto;
import com.example.veebilehekala.mapper.CustomerMapper;
import com.example.veebilehekala.repository.Customer;
import com.example.veebilehekala.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SignupService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public Customer addCustomer(CustomerDto customerDto) {
        Customer customer = new Customer();
        customer.setPassword(customerDto.getPassword());
        customer.setName(customerDto.getName());
        customerRepository.save(customer);
        return customer;
    }

    public List<Customer> getCustomers() {
        return customerRepository.findAll();
    }
}
