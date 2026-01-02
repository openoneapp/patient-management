package com.o1a.auth_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.o1a.auth_service.model.User;

public interface userRepository extends JpaRepository<User, Object>{
    Optional<User> findByEmail(String email);
}
