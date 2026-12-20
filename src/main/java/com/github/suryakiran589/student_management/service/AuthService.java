package com.github.suryakiran589.student_management.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.github.suryakiran589.student_management.dto.AuthResponseDTO;
import com.github.suryakiran589.student_management.dto.LoginRequestDTO;
import com.github.suryakiran589.student_management.dto.RegisterRequestDTO;
import com.github.suryakiran589.student_management.entity.User;
import com.github.suryakiran589.student_management.entity.UserRole;
import com.github.suryakiran589.student_management.exception.EmailAlreadyExistsException;
import com.github.suryakiran589.student_management.exception.InvalidCredentialsException;
import com.github.suryakiran589.student_management.repository.UserRepository;
import com.github.suryakiran589.student_management.security.JwtService;

import jakarta.transaction.Transactional;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    public AuthService(PasswordEncoder passwordEncoder,UserRepository userRepository,JwtService jwtService){
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @Transactional
    public void registerUser(RegisterRequestDTO registerRequestDTO){
        Optional<User> existingUser = userRepository.findByEmail(registerRequestDTO.getEmail());
        if(existingUser.isPresent()){
            throw new EmailAlreadyExistsException(registerRequestDTO.getEmail());
        }
        String encodedPassword = passwordEncoder.encode(registerRequestDTO.getPassword());
        User user = new User();
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(encodedPassword);
        user.setName(registerRequestDTO.getName());
        user.setRole(UserRole.STUDENT);
        userRepository.save(user);
    }

    public AuthResponseDTO login(LoginRequestDTO loginRequestDTO) {

    User user = userRepository.findByEmail(loginRequestDTO.getEmail())
            .orElseThrow(() -> new InvalidCredentialsException());

    if (!passwordEncoder.matches(
        loginRequestDTO.getPassword(),
        user.getPassword())) {
    throw new InvalidCredentialsException();
    
}
    String token = jwtService.generateToken(user);

    return new AuthResponseDTO(token, "Bearer");

}

    
    
}
