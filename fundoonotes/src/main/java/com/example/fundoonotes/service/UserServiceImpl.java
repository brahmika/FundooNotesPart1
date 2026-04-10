package com.example.fundoonotes.service;

import com.example.fundoonotes.dto.*;
import com.example.fundoonotes.User.*;
import com.example.fundoonotes.repository.UserRepository;
import com.example.fundoonotes.service.UserService;
import com.example.fundoonotes.dto.*;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor // Automatically generates the constructor for final fields
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserResponseDto register(UserRegisterRequestDto dto) {
        // 1. Check if email exists
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        // 2. Map DTO to Entity and Encode Password
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        // 3. Save and return response
        User savedUser = userRepository.save(user);
        return new UserResponseDto(savedUser.getId(), savedUser.getFirstName(), savedUser.getEmail());
    }

    @Override
    public LoginResponseDto login(LoginRequestDto dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = tokenUtil.generateToken(user.getId());
        return new LoginResponseDto(token, "Login successful");
    }
}