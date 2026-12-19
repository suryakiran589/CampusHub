package com.github.suryakiran589.student_management.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.suryakiran589.student_management.dto.RegisterRequestDTO;
import com.github.suryakiran589.student_management.service.AuthService;

import jakarta.validation.Valid;

@RestController
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService){
        this.authService = authService;
    }
    @PostMapping("/auth/register")
    public ResponseEntity<String> registerUser(@Valid RegisterRequestDTO registerRequestDTO){
        authService.registerUser(registerRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }
}
