package com.example.hospital_management_system.DTO;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SignupResponseDto {

    private Long userId;
    private String fullName;
    private String email;
    private Set<String> roles;
}
