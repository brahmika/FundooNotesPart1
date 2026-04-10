package com.example.fundoonotes.service;

import com.example.fundoonotes.dto.UserRegisterRequestDto;
import com.example.fundoonotes.dto.UserResponseDto;
import com.example.fundoonotes.dto.LoginRequestDto;
import com.example.fundoonotes.dto.LoginResponseDto;

public interface UserService {
    UserResponseDto register(UserRegisterRequestDto requestDto);
    LoginResponseDto login(LoginRequestDto requestDto);
}