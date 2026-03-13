package com.hospital.hms.repository;

import com.hospital.hms.entity.Appointment;
import com.hospital.hms.entity.Appointment.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * AppointmentRepository - database operations for Appointment entity.
 * 
 * Notice: we use JPQL (@Query) for complex queries.
 * JPQL works with Entity class names, not table names.
 */
@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Get all appointments for a patient (ordered by date descending)
    List<Appointment> findByPatientIdOrderByAppointmentDateDesc(Long patientId);

    // Get all appointments for a doctor
    List<Appointment> findByDoctorIdOrderByAppointmentDateAsc(Long doctorId);

    // Get appointments by status
    List<Appointment> findByStatus(AppointmentStatus status);

    // Count appointments by status
    long countByStatus(AppointmentStatus status);

    // Get today's appointments
    List<Appointment> findByAppointmentDate(LocalDate date);

    long countByAppointmentDate(LocalDate date);

    // Check if a doctor already has an appointment at a specific date and time
    // (to prevent double-booking)
    boolean existsByDoctorIdAndAppointmentDateAndAppointmentTime(
            Long doctorId, LocalDate date, java.time.LocalTime time);

    // JPQL query - count appointments per doctor (for statistics)
    @Query("SELECT a.doctor.fullName, COUNT(a) FROM Appointment a GROUP BY a.doctor.fullName ORDER BY COUNT(a) DESC")
    List<Object[]> countAppointmentsPerDoctor();

    // Get appointments for a patient and a specific status
    List<Appointment> findByPatientIdAndStatus(Long patientId, AppointmentStatus status);

    // Get latest token number for a doctor on a specific date
    @Query("SELECT MAX(a.tokenNumber) FROM Appointment a WHERE a.doctor.id = :doctorId AND a.appointmentDate = :date")
    Integer findMaxTokenNumberByDoctorAndDate(@Param("doctorId") Long doctorId, @Param("date") LocalDate date);
}