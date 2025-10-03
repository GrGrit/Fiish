package com.example.veebilehekala.controller;

import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private Integer organizationId;
}
