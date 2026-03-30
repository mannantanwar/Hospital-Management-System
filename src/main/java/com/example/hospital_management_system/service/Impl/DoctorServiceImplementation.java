package com.example.hospital_management_system.service.Impl;

import com.example.hospital_management_system.DTO.DoctorRequestDto;
import com.example.hospital_management_system.entity.Department;
import com.example.hospital_management_system.entity.Doctor;
import com.example.hospital_management_system.repository.DepartmentRepository;
import com.example.hospital_management_system.repository.DoctorRepository;
import com.example.hospital_management_system.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImplementation implements DoctorService {
    private  final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public Doctor createDoctor(DoctorRequestDto doctorRequestDto) {
        doctorRepository.findByEmail(doctorRequestDto.getEmail()).ifPresent(d -> {
            throw new RuntimeException("Doctor already exists with email: " + doctorRequestDto.getEmail());
        });
        Department department = departmentRepository.findById(doctorRequestDto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + doctorRequestDto.getDepartmentId()));

        Doctor doctor = new Doctor();
        doctor.setName(doctorRequestDto.getName());
//        doctor.setSpecialization(doctorRequestDto.getSpecialization());
        doctor.setEmail(doctorRequestDto.getEmail());
        doctor.setPhone(doctorRequestDto.getPhone());
        doctor.setDepartment(department);

        return doctorRepository.save(doctor);
    }

    @Override
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));
    }

    @Override
    public List<Doctor> getAllDoctors(){
        return doctorRepository.findAll();
    }

    @Override
    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

}
