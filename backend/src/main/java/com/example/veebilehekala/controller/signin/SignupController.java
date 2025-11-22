package com.example.veebilehekala.controller.signIn;

import com.example.veebilehekala.service.SignupService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
public class SignupController {

    private final SignupService signupService;
    private static final Logger log = LoggerFactory.getLogger(SignupController.class);

    @PostMapping("public/signin")
    public ResponseEntity<?> addCustomer(@RequestBody SignInRequestDto signInRequestDto) {
        try {
            SignInRequestResponseDto response = signupService.addCustomer(signInRequestDto);
            return ResponseEntity.ok().body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body("Something went wrong (:");
        }
    }

    @PostMapping("public/login")
    public ResponseEntity<?> customerLogin(@RequestBody LoginRequestDto loginRequestDto) {
        try {
            SignInRequestResponseDto response = signupService.checkLogin(loginRequestDto);
            return ResponseEntity.ok().body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
    }

    @GetMapping("me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
        if (authentication == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not authenticated");
        }
        String username = authentication.getName();

        ProfileDto profileDto = signupService.getCurrentUser(username);

        return ResponseEntity.ok().body(profileDto);
    }
}
