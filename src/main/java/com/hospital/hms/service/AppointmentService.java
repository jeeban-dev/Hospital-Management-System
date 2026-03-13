package com.hospital.hms.service;

import com.hospital.hms.dto.request.AppointmentRequest;
import com.hospital.hms.dto.response.AppointmentResponse;

import java.util.List;

public interface AppointmentService {
    AppointmentResponse bookAppointment(AppointmentRequest request);
    AppointmentResponse getAppointmentById(Long id);
    List<AppointmentResponse> getAllAppointments();
    List<AppointmentResponse> getAppointmentsByPatient(Long patientId);
    List<AppointmentResponse> getAppointmentsByDoctor(Long doctorId);
    AppointmentResponse cancelAppointment(Long id);
    AppointmentResponse confirmAppointment(Long id);
    AppointmentResponse completeAppointment(Long id);
    long getTotalAppointmentCount();
}