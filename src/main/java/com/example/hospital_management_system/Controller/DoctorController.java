package com.example.hospital_management_system.Controller;

import com.example.hospital_management_system.DTO.DoctorRequestDto;
import com.example.hospital_management_system.DTO.DoctorResponseDto;
import com.example.hospital_management_system.entity.Doctor;
import com.example.hospital_management_system.service.DepartmentService;
import com.example.hospital_management_system.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    @PreAuthorize("hasAuthority('DOCTOR_CREATE')")
    public DoctorResponseDto createDoctor(@Valid @RequestBody DoctorRequestDto doctorRequestDto) {
        return doctorService.createDoctor(doctorRequestDto);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('DOCTOR_READ')")
    public List<DoctorResponseDto> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('DOCTOR_READ')")
    public DoctorResponseDto getDoctorById(@PathVariable Long id) {
        return doctorService.getDoctorById(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('DOCTOR_DELETE')")
    public String deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return "Doctor deleted successfully";
    }
}
