package com.o1a.auth_service.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.o1a.auth_service.dto.LoginRequestDTO;
import com.o1a.auth_service.util.JwtUtil;

import io.jsonwebtoken.JwtException;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class authService {
    private final userService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public Optional<String> authenticate(LoginRequestDTO loginRequestDTO) {
        if (loginRequestDTO.getEmail() == null) {
            throw new IllegalArgumentException("Email is required");
        }
        return userService.findByEmail(loginRequestDTO.getEmail())
                .filter(u -> passwordEncoder.matches(loginRequestDTO.getPassword(), u.getPassword()))
                .map(u -> jwtUtil.generateToken(u.getEmail(), u.getRole()));
    }

    public boolean validateToken(String token) {
        try {
            jwtUtil.validateToken(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

}