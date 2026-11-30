package com.novalis.appointment_management.repository;

import com.novalis.appointment_management.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    boolean existsByCustomerIdAndAppointmentDateAndStartTime(
            Long customerId,
            LocalDate appointmentDate,
            LocalDateTime startTime
    );
}