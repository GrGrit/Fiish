package com.example.veebilehekala.controller.signin;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProfileResponseDto {
    private String username;
    private Integer id;
    private List<String> roles;
}
