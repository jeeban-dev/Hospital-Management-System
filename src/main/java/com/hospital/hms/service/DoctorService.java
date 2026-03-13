package com.hospital.hms.service;

import com.hospital.hms.dto.request.DoctorRequest;
import com.hospital.hms.dto.response.DoctorResponse;

import java.util.List;

public interface DoctorService {
    DoctorResponse addDoctor(DoctorRequest request);
    DoctorResponse getDoctorById(Long id);
    List<DoctorResponse> getAllDoctors();
    List<DoctorResponse> getActiveDoctors();
    List<DoctorResponse> getDoctorsBySpecialization(String specialization);
    DoctorResponse updateDoctor(Long id, DoctorRequest request);
    void deactivateDoctor(Long id);
    long getTotalDoctorCount();
}