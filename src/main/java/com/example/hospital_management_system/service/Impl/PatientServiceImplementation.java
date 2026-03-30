package com.example.hospital_management_system.service.Impl;

import com.example.hospital_management_system.entity.Patient;
import com.example.hospital_management_system.repository.PatientRepository;
import com.example.hospital_management_system.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Service
@RequiredArgsConstructor

public class PatientServiceImplementation implements PatientService {
    private final PatientRepository patientRepository;
    @Override
    public Patient createPatient(Patient patient){
        patientRepository.findByEmail(patient.getEmail())
                .ifPresent(p -> {
                    throw new RuntimeException("Patient already exists with email: " + patient.getEmail());
                });

        return patientRepository.save(patient);
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
    }

    @Override
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}
