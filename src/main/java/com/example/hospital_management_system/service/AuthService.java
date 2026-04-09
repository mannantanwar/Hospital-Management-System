package com.example.hospital_management_system.service;



import com.example.hospital_management_system.DTO.AuthResponseDto;
import com.example.hospital_management_system.DTO.LoginRequestDto;
import com.example.hospital_management_system.DTO.SignupRequestDto;
import com.example.hospital_management_system.DTO.SignupResponseDto;


public interface AuthService {

    SignupResponseDto signup(SignupRequestDto signupRequestDto);

    AuthResponseDto login(LoginRequestDto loginRequestDto);
}