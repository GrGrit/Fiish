package com.example.veebilehekala.controller.signIn;

import lombok.Data;

@Data
public class SignInRequestDto {
    private Long id;
    private String name;
    private String password;
}
