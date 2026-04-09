package com.example.hospital_management_system.Controller;


import com.example.hospital_management_system.DTO.AuthResponseDto;
import com.example.hospital_management_system.DTO.LoginRequestDto;
import com.example.hospital_management_system.DTO.SignupRequestDto;
import com.example.hospital_management_system.DTO.SignupResponseDto;
import com.example.hospital_management_system.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public SignupResponseDto signup(@Valid @RequestBody SignupRequestDto signupRequestDto) {
        return authService.signup(signupRequestDto);
    }

    @PostMapping("/login")
    public AuthResponseDto login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        return authService.login(loginRequestDto);
    }
}