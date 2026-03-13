package com.hospital.hms.repository;

import com.hospital.hms.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * PatientRepository - handles all database operations for Patient.
 * 
 * By extending JpaRepository<Patient, Long>, we automatically get:
 * - save(), findById(), findAll(), deleteById(), count(), existsById()
 * - And many more!
 * 
 * We can also define CUSTOM queries using method naming convention.
 * Spring Data JPA will automatically generate the SQL for us!
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Custom query: SELECT * FROM patients WHERE email = ?
    Optional<Patient> findByEmail(String email);

    // Custom query: SELECT COUNT(*) > 0 FROM patients WHERE email = ?
    boolean existsByEmail(String email);
}