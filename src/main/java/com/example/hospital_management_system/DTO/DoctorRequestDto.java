package com.example.hospital_management_system.DTO;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DoctorRequestDto {
    private String name;
//    private String specialization;
    private String email;
    private String phone;
    private Long departmentId;
}
