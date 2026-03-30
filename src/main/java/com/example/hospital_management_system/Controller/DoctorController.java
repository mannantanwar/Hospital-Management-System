package com.example.hospital_management_system.Controller;

import com.example.hospital_management_system.DTO.DoctorRequestDto;
import com.example.hospital_management_system.entity.Doctor;
import com.example.hospital_management_system.service.DepartmentService;
import com.example.hospital_management_system.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final  DoctorService doctorService;

    @PostMapping
    public Doctor createDoctor(@RequestBody DoctorRequestDto doctorRequestDto) {
        return doctorService.createDoctor(doctorRequestDto);
    }

    @GetMapping
    public List<Doctor> getallDoctors(){
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id){
        return doctorService.getDoctorById(id);
    }

    @DeleteMapping("/{id}")
    public String  deleteDoctorById(@PathVariable Long id){
        doctorService.deleteDoctor(id);
        return "Doctor deleted successfully";
    }

}
