package com.example.hospital_management_system.Controller;

import com.example.hospital_management_system.DTO.PatientRequestDto;
import com.example.hospital_management_system.DTO.PatientResponseDto;
import com.example.hospital_management_system.entity.Patient;
import com.example.hospital_management_system.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    @PreAuthorize("hasAuthority('PATIENT_CREATE')")
    public PatientResponseDto createPatient(@RequestBody PatientRequestDto patient) {
        return patientService.createPatient(patient);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('PATIENT_CREATE')")
    public List<PatientResponseDto> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('PATIENT_READ')")
    public PatientResponseDto getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PATIENT_READ')")
    public String deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return "Patient deleted successfully";
    }
}
