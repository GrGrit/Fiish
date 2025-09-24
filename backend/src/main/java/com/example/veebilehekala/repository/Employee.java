package com.example.veebilehekala.repository;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Employee {
    @Id
    private Integer id;

    private String name;
    private Integer organizationId;
}
