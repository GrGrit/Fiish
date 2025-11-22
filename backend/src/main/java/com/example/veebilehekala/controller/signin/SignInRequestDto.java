package com.example.veebilehekala.controller.signIn;

import lombok.Data;

@Data
public class SignInRequestDto {
    private String name;
    private String username;
    private String email;
    private String password;
}
