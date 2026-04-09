package com.example.hospital_management_system.service.Impl;


import com.example.hospital_management_system.DTO.AuthResponseDto;
import com.example.hospital_management_system.DTO.LoginRequestDto;
import com.example.hospital_management_system.DTO.SignupRequestDto;
import com.example.hospital_management_system.DTO.SignupResponseDto;
import com.example.hospital_management_system.entity.Role;
import com.example.hospital_management_system.entity.User;
import com.example.hospital_management_system.exception.DuplicateResourceException;
import com.example.hospital_management_system.exception.ResourceNotFoundException;
import com.example.hospital_management_system.repository.RoleRepository;
import com.example.hospital_management_system.repository.UserRepository;
import com.example.hospital_management_system.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.hospital_management_system.security.CustomUserDetails;
import com.example.hospital_management_system.security.JwtService;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final JwtService jwtService;

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    public SignupResponseDto signup(SignupRequestDto signupRequestDto) {

        userRepository.findByEmail(signupRequestDto.getEmail())
                .ifPresent(user -> {
                    throw new DuplicateResourceException("User already exists with email: " + signupRequestDto.getEmail());
                });

        Role role = roleRepository.findByName(signupRequestDto.getRoleName())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + signupRequestDto.getRoleName()));

        User user = new User();
        user.setFullName(signupRequestDto.getFullName());
        user.setEmail(signupRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        user.setEnabled(true);
        user.setRoles(Set.of(role));

        User savedUser = userRepository.save(user);

        Set<String> roles = savedUser.getRoles()
                .stream()
                .map(r -> r.getName().name())
                .collect(Collectors.toSet());

        return new SignupResponseDto(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail(),
                roles
        );
    }

    @Override
    public AuthResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getEmail(),
                        loginRequestDto.getPassword()
                )
        );

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();

        String jwtToken = jwtService.generateToken(userDetails);

        Set<String> roles = user.getRoles()
                .stream()
                .map(r -> r.getName().name())
                .collect(Collectors.toSet());

        return new AuthResponseDto(
                "Login successful",
                jwtToken,
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                roles
        );
    }
}