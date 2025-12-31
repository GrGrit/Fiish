package com.example.veebilehekala.controller.signin;

import lombok.Builder;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Builder
public class LoginRequestDto {
    @Schema(description = "Username", example = "john.doe")
    private String username;
    @Schema(description = "Password", example = "password")
    private String password;
}
