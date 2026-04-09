package com.example.hospital_management_system.service.Impl;



import com.example.hospital_management_system.DTO.DoctorRequestDto;
import com.example.hospital_management_system.DTO.DoctorResponseDto;
import com.example.hospital_management_system.entity.Department;
import com.example.hospital_management_system.entity.Doctor;
import com.example.hospital_management_system.exception.DuplicateResourceException;
import com.example.hospital_management_system.exception.ResourceNotFoundException;
import com.example.hospital_management_system.repository.DepartmentRepository;
import com.example.hospital_management_system.repository.DoctorRepository;
import com.example.hospital_management_system.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public DoctorResponseDto createDoctor(DoctorRequestDto doctorRequestDto) {

        doctorRepository.findByEmail(doctorRequestDto.getEmail())
                .ifPresent(d -> {
                    throw new DuplicateResourceException("Doctor already exists with email: " + doctorRequestDto.getEmail());
                });

        Department department = departmentRepository.findById(doctorRequestDto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + doctorRequestDto.getDepartmentId()));

        Doctor doctor = new Doctor();
        doctor.setName(doctorRequestDto.getName());
//        doctor.setSpecialization(doctorRequestDto.getSpecialization());
        doctor.setEmail(doctorRequestDto.getEmail());
        doctor.setPhone(doctorRequestDto.getPhone());
        doctor.setDepartment(department);

        Doctor savedDoctor = doctorRepository.save(doctor);

        return mapToResponseDto(savedDoctor);
    }

    @Override
    public List<DoctorResponseDto> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public DoctorResponseDto getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));

        return mapToResponseDto(doctor);
    }

    @Override
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    private DoctorResponseDto mapToResponseDto(Doctor doctor) {
        return new DoctorResponseDto(
                doctor.getId(),
                doctor.getName(),
//                doctor.getSpecialization(),
                doctor.getEmail(),
                doctor.getPhone(),
                doctor.getDepartment() != null ? doctor.getDepartment().getId() : null,
                doctor.getDepartment() != null ? doctor.getDepartment().getName() : null
        );
    }
}