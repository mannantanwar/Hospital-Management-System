package com.example.hospital_management_system.service;

import com.example.hospital_management_system.DTO.PatientRequestDto;
import com.example.hospital_management_system.DTO.PatientResponseDto;
import com.example.hospital_management_system.entity.Patient;

import java.util.List;

public interface PatientService {
    PatientResponseDto createPatient(PatientRequestDto patient);
    List<PatientResponseDto> getAllPatients();
    PatientResponseDto getPatientById(Long id);
//    Patient updatePatient(int id, Patient patient);
    void deletePatient(Long id);
}
