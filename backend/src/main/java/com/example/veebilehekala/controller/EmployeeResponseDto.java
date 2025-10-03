package com.example.veebilehekala.controller;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeResponseDto {
    private Integer id;
    private String firstName;
    private Integer organizationId;
}
