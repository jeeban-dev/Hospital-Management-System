package com.hospital.hms.repository;

import com.hospital.hms.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * DoctorRepository - database operations for Doctor entity.
 */
@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    Optional<Doctor> findByEmail(String email);

    boolean existsByEmail(String email);

    // Get only active doctors
    List<Doctor> findByIsActiveTrue();

    // Get doctors by specialization
    List<Doctor> findBySpecializationContainingIgnoreCase(String specialization);

    // Count active doctors
    long countByIsActiveTrue();
}