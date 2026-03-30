package com.example.hospital_management_system.service;

import com.example.hospital_management_system.DTO.DoctorRequestDto;
import com.example.hospital_management_system.entity.Doctor;

import java.util.List;

public interface DoctorService {
    Doctor createDoctor(DoctorRequestDto doctorRequestDto);

    List<Doctor> getAllDoctors();

    Doctor getDoctorById(Long id);

    void deleteDoctor(Long id);
}
