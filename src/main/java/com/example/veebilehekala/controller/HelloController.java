package com.example.veebilehekala.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
public class HelloController {

    @GetMapping("/")    //http://localhost:8080
    public UserDto hello() {
        UserDto user = new UserDto();
        user.setId(1L);
        user.setFirstName("Markus");
        user.setLastName("Kapp");
        return user;
    }

    @GetMapping("users/{userId}")
    public String hello3(@PathVariable Long userId, @RequestParam(required = false) Long test) {
        return "Hello user: " + userId + " Test value: " + test;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<String> helloPost(@RequestBody UserDto user) {
        return ResponseEntity.ok("created");
    }
}