package com.github.suryakiran589.student_management.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.github.suryakiran589.student_management.dto.RegisterRequestDTO;
import com.github.suryakiran589.student_management.entity.User;
import com.github.suryakiran589.student_management.entity.UserRole;
import com.github.suryakiran589.student_management.exception.EmailAlreadyExistsException;
import com.github.suryakiran589.student_management.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    public AuthService(PasswordEncoder passwordEncoder,UserRepository userRepository){
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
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
}
