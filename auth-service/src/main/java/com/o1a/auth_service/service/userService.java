package com.o1a.auth_service.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.o1a.auth_service.model.User;
import com.o1a.auth_service.repository.userRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class userService {
    private final userRepository userRepository;

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

}
