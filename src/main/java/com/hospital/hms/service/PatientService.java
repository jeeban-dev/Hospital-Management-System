package com.hospital.hms.service;

import com.hospital.hms.dto.request.LoginRequest;
import com.hospital.hms.dto.request.PatientRegisterRequest;
import com.hospital.hms.dto.response.PatientResponse;

import java.util.List;

/**
 * PatientService Interface - defines the contract for patient operations.
 * 
 * Why use interface + implementation?
 * - Clean code principle: program to interfaces, not implementations
 * - Easy to swap implementation (e.g., for testing with mocks)
 * - Separation of concerns
 */
public interface PatientService {

    PatientResponse registerPatient(PatientRegisterRequest request);

    PatientResponse loginPatient(LoginRequest request);

    PatientResponse getPatientById(Long id);

    List<PatientResponse> getAllPatients();

    long getTotalPatientCount();
}