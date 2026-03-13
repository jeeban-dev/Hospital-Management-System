package com.hospital.hms.service.impl;

import com.hospital.hms.dto.request.LoginRequest;
import com.hospital.hms.dto.request.PatientRegisterRequest;
import com.hospital.hms.dto.response.PatientResponse;
import com.hospital.hms.entity.Patient;
import com.hospital.hms.exception.DuplicateResourceException;
import com.hospital.hms.exception.InvalidCredentialsException;
import com.hospital.hms.exception.ResourceNotFoundException;
import com.hospital.hms.repository.PatientRepository;
import com.hospital.hms.service.PatientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * PatientServiceImpl - the actual implementation of PatientService.
 * 
 * @Service marks this as a Spring service component (business logic layer).
 * 
 * Key responsibilities:
 * 1. Business logic (e.g., check if email already exists before registering)
 * 2. Convert Entity <-> DTO
 * 3. Throw appropriate exceptions
 * 4. Logging
 */
@Service
public class PatientServiceImpl implements PatientService {

    private static final Logger logger = LoggerFactory.getLogger(PatientServiceImpl.class);

    // Constructor injection (preferred over @Autowired field injection)
    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    /**
     * Register a new patient.
     * Business logic: email must be unique.
     */
    @Override
    public PatientResponse registerPatient(PatientRegisterRequest request) {
        logger.info("Attempting to register patient with email: {}", request.getEmail());

        // BUSINESS LOGIC: Check if email already exists
        if (patientRepository.existsByEmail(request.getEmail())) {
            logger.warn("Registration failed - Email already exists: {}", request.getEmail());
            throw new DuplicateResourceException("Patient", "email", request.getEmail());
        }

        // Convert DTO to Entity
        Patient patient = new Patient();
        patient.setFullName(request.getFullName());
        patient.setEmail(request.getEmail().toLowerCase());
        // NOTE: In production, ALWAYS hash passwords (use BCrypt)
        // For simplicity in this project, we store as-is
        patient.setPassword(request.getPassword());
        patient.setPhone(request.getPhone());
        patient.setGender(request.getGender());
        patient.setAddress(request.getAddress());
        patient.setBloodGroup(request.getBloodGroup());

        // Parse date of birth if provided
        if (request.getDateOfBirth() != null && !request.getDateOfBirth().isEmpty()) {
            patient.setDateOfBirth(LocalDate.parse(request.getDateOfBirth()));
        }

        // Save to database
        Patient savedPatient = patientRepository.save(patient);
        logger.info("Patient registered successfully with ID: {}", savedPatient.getId());

        // Convert Entity to Response DTO
        return mapToResponse(savedPatient);
    }

    /**
     * Patient login - simple email + password check.
     * In production, you'd use BCrypt password matching + JWT tokens.
     */
    @Override
    public PatientResponse loginPatient(LoginRequest request) {
        logger.info("Login attempt for email: {}", request.getEmail());

        // Find patient by email
        Patient patient = patientRepository.findByEmail(request.getEmail().toLowerCase())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        // Check password match (simple comparison - not production ready!)
        if (!patient.getPassword().equals(request.getPassword())) {
            logger.warn("Login failed for email: {} - wrong password", request.getEmail());
            throw new InvalidCredentialsException("Invalid email or password");
        }

        logger.info("Login successful for patient ID: {}", patient.getId());
        return mapToResponse(patient);
    }

    @Override
    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", "id", id));
        return mapToResponse(patient);
    }

    @Override
    public List<PatientResponse> getAllPatients() {
        logger.info("Fetching all patients");
        return patientRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public long getTotalPatientCount() {
        return patientRepository.count();
    }

    /**
     * Private helper method: converts Patient entity to PatientResponse DTO.
     * We do NOT include password in the response!
     */
    private PatientResponse mapToResponse(Patient patient) {
        PatientResponse response = new PatientResponse();
        response.setId(patient.getId());
        response.setFullName(patient.getFullName());
        response.setEmail(patient.getEmail());
        response.setPhone(patient.getPhone());
        response.setDateOfBirth(patient.getDateOfBirth());
        response.setGender(patient.getGender());
        response.setAddress(patient.getAddress());
        response.setBloodGroup(patient.getBloodGroup());
        response.setCreatedAt(patient.getCreatedAt());
        return response;
    }
}