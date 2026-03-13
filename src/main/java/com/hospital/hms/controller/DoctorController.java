package com.hospital.hms.controller;

import com.hospital.hms.dto.request.DoctorRequest;
import com.hospital.hms.dto.response.ApiResponse;
import com.hospital.hms.dto.response.DoctorResponse;
import com.hospital.hms.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * DoctorController - handles HTTP requests for doctor management.
 */
@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    /** POST /api/doctors - Add a new doctor */
    @PostMapping
    public ResponseEntity<ApiResponse<DoctorResponse>> addDoctor(
            @Valid @RequestBody DoctorRequest request) {

        DoctorResponse doctor = doctorService.addDoctor(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Doctor added successfully!", doctor));
    }

    /** GET /api/doctors - Get all doctors */
    @GetMapping
    public ResponseEntity<ApiResponse<List<DoctorResponse>>> getAllDoctors() {
        List<DoctorResponse> doctors = doctorService.getAllDoctors();
        return ResponseEntity.ok(ApiResponse.success("Doctors fetched successfully", doctors));
    }

    /** GET /api/doctors/active - Get only active doctors */
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<DoctorResponse>>> getActiveDoctors() {
        List<DoctorResponse> doctors = doctorService.getActiveDoctors();
        return ResponseEntity.ok(ApiResponse.success("Active doctors fetched", doctors));
    }

    /** GET /api/doctors/{id} - Get doctor by ID */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorResponse>> getDoctorById(@PathVariable Long id) {
        DoctorResponse doctor = doctorService.getDoctorById(id);
        return ResponseEntity.ok(ApiResponse.success("Doctor fetched successfully", doctor));
    }

    /** GET /api/doctors/specialization/{spec} - Search by specialization */
    @GetMapping("/specialization/{spec}")
    public ResponseEntity<ApiResponse<List<DoctorResponse>>> getDoctorsBySpecialization(
            @PathVariable String spec) {
        List<DoctorResponse> doctors = doctorService.getDoctorsBySpecialization(spec);
        return ResponseEntity.ok(ApiResponse.success("Doctors fetched by specialization", doctors));
    }

    /** PUT /api/doctors/{id} - Update doctor */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorResponse>> updateDoctor(
            @PathVariable Long id, @Valid @RequestBody DoctorRequest request) {
        DoctorResponse doctor = doctorService.updateDoctor(id, request);
        return ResponseEntity.ok(ApiResponse.success("Doctor updated successfully", doctor));
    }

    /** DELETE /api/doctors/{id} - Deactivate doctor */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deactivateDoctor(@PathVariable Long id) {
        doctorService.deactivateDoctor(id);
        return ResponseEntity.ok(ApiResponse.success("Doctor deactivated successfully"));
    }
}