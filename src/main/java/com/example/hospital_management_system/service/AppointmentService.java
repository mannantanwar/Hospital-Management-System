package com.example.hospital_management_system.service;

import com.example.hospital_management_system.DTO.AppointmentRequestDto;
import com.example.hospital_management_system.DTO.AppointmentResponseDto;

import java.util.List;

public interface AppointmentService {
    AppointmentResponseDto createAppointment(AppointmentRequestDto appointmentRequestDto);

    List<AppointmentResponseDto> getAllAppointments();

    AppointmentResponseDto getAppointmentById(Long id);

    void deleteAppointment(Long id);
}
