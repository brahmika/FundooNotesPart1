package com.example.fundoonotes.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequestDto {
    @Email @NotBlank
    private String email;
    @NotBlank
    private String password;
}