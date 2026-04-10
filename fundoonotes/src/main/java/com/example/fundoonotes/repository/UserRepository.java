package com.example.fundoonotes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository //
public interface UserRepository extends JpaRepository<User, Long> {
    // Custom query to find a user by email for login/validation
    Optional<User> findByEmail(String email);
}