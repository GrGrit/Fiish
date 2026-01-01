package com.example.veebilehekala.controller.signin;

import lombok.Data;

import java.util.List;

@Data
public class ProfileResponseDto {
    private String username;
    private Integer id;
    private List<String> roles;
}
