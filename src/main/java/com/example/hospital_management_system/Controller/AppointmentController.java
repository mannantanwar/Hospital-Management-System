package com.example.hospital_management_system.Controller;
import com.example.hospital_management_system.DTO.AppointmentRequestDto;
import com.example.hospital_management_system.DTO.AppointmentResponseDto;
import com.example.hospital_management_system.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    @PreAuthorize("hasAuthority('APPOINTMENT_CREATE')")
    public AppointmentResponseDto createAppointment(@Valid @RequestBody AppointmentRequestDto appointmentRequestDto) {
        return appointmentService.createAppointment(appointmentRequestDto);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('APPOINTMENT_CREATE')")
    public List<AppointmentResponseDto> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('APPOINTMENT_READ')")
    public AppointmentResponseDto getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('APPOINTMENT_DELETE')")
    public String deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return "Appointment deleted successfully";
    }
}
