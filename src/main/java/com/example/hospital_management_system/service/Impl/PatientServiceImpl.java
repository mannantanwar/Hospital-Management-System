package com.example.hospital_management_system.service.Impl;

import com.example.hospital_management_system.DTO.PatientRequestDto;
import com.example.hospital_management_system.DTO.PatientResponseDto;
import com.example.hospital_management_system.entity.Patient;
import com.example.hospital_management_system.exception.DuplicateResourceException;
import com.example.hospital_management_system.exception.ResourceNotFoundException;
import com.example.hospital_management_system.repository.PatientRepository;
import com.example.hospital_management_system.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor

public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    @Override
    public PatientResponseDto createPatient(PatientRequestDto patient){
        patientRepository.findByEmail(patient.getEmail())
                .ifPresent(p -> {
                    throw new DuplicateResourceException("Patient already exists with email: " + patient.getEmail());
                });
        Patient new_patient = new Patient();
        new_patient.setName(patient.getName());
        new_patient.setAge(patient.getAge());
        new_patient.setGender(patient.getGender());
        new_patient.setEmail(patient.getEmail());
        new_patient.setAddress(patient.getAddress());
        new_patient.setDob(patient.getDateOfBirth());

        Patient savedPatient = patientRepository.save(new_patient);

        return mapToResponseDto(savedPatient);

    }

    @Override
    public List<PatientResponseDto> getAllPatients() {
        return patientRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public PatientResponseDto getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        return mapToResponseDto(patient);
    }

    @Override
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }

    private PatientResponseDto mapToResponseDto(Patient patient) {
        return new PatientResponseDto(
                patient.getId(),
                patient.getName(),
                patient.getAge(),
                patient.getGender(),
                patient.getEmail(),
                patient.getAddress(),
                patient.getDob()
        );
    }
}
