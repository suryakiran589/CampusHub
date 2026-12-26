package com.github.suryakiran589.student_management.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.suryakiran589.student_management.dto.AuthResponseDTO;
import com.github.suryakiran589.student_management.dto.LoginRequestDTO;
import com.github.suryakiran589.student_management.dto.RegisterRequestDTO;
import com.github.suryakiran589.student_management.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService){
        this.authService = authService;
    }
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequestDTO registerRequestDTO){
        authService.registerUser(registerRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }

    @PostMapping("/login")
public ResponseEntity<AuthResponseDTO> login(
        @Valid @RequestBody LoginRequestDTO loginRequestDTO) {

    return ResponseEntity.ok(authService.login(loginRequestDTO));
}
}
