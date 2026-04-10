package com.example.fundoonotes.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserRegisterRequestDto {
    @NotBlank(message = "First name is required") // [cite: 214]
    private String firstName;

    @Email(message = "Enter a valid email") // [cite: 215]
    private String email;

    @NotBlank(message = "Password is required") // [cite: 216]
    private String password;

    // Getters and Setters [cite: 217]
}