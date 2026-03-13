package com.hospital.hms.controller;

import com.hospital.hms.dto.request.LoginRequest;
import com.hospital.hms.dto.request.PatientRegisterRequest;
import com.hospital.hms.dto.response.ApiResponse;
import com.hospital.hms.dto.response.PatientResponse;
import com.hospital.hms.service.PatientService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * PatientController - handles HTTP requests related to patients.
 * 
 * @RestController = @Controller + @ResponseBody (auto-converts return to JSON)
 * @RequestMapping sets the base URL for all endpoints in this controller
 * @CrossOrigin allows requests from the frontend (HTML pages)
 */
@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")
public class PatientController {

    private static final Logger logger = LoggerFactory.getLogger(PatientController.class);

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    /**
     * POST /api/patients/register
     * Register a new patient.
     * 
     * @Valid triggers validation on PatientRegisterRequest fields.
     * If validation fails, GlobalExceptionHandler handles it automatically.
     */
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<PatientResponse>> registerPatient(
            @Valid @RequestBody PatientRegisterRequest request) {

        logger.info("POST /api/patients/register called");
        PatientResponse patient = patientService.registerPatient(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Patient registered successfully!", patient));
    }

    /**
     * POST /api/patients/login
     * Patient login.
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<PatientResponse>> loginPatient(
            @Valid @RequestBody LoginRequest request) {

        logger.info("POST /api/patients/login called for: {}", request.getEmail());
        PatientResponse patient = patientService.loginPatient(request);
        return ResponseEntity.ok(ApiResponse.success("Login successful!", patient));
    }

    /**
     * GET /api/patients/{id}
     * Get patient by ID.
     * 
     * @PathVariable extracts {id} from the URL.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> getPatientById(@PathVariable Long id) {
        PatientResponse patient = patientService.getPatientById(id);
        return ResponseEntity.ok(ApiResponse.success("Patient fetched successfully", patient));
    }

    /**
     * GET /api/patients
     * Get all patients (admin use).
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<PatientResponse>>> getAllPatients() {
        List<PatientResponse> patients = patientService.getAllPatients();
        return ResponseEntity.ok(ApiResponse.success("Patients fetched successfully", patients));
    }
}