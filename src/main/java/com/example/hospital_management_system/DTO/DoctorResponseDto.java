package com.example.hospital_management_system.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DoctorResponseDto {

    private Long id;
    private String name;
//    private String specialization;
    private String email;
    private String phone;
    private Long departmentId;
    private String departmentName;
}