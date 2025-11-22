package com.example.veebilehekala.repository;

import com.example.veebilehekala.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SignInRepository extends JpaRepository<Customer, Integer> {
    Optional<Customer> findByUsernameIgnoreCase(String username);
}
