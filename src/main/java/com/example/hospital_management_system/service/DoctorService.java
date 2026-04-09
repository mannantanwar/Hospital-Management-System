package com.example.hospital_management_system.service;

import com.example.hospital_management_system.DTO.DoctorRequestDto;
import com.example.hospital_management_system.DTO.DoctorResponseDto;
import com.example.hospital_management_system.entity.Doctor;

import java.util.List;

public interface DoctorService {
    DoctorResponseDto createDoctor(DoctorRequestDto doctorRequestDto);

    List<DoctorResponseDto> getAllDoctors();

    DoctorResponseDto getDoctorById(Long id);

    void deleteDoctor(Long id);
}
