package com.novalis.appointment_management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @Column(name = "appointment_id")
    private UUID appointmentId;

    @NotNull(message = "Patient Id is required")
    @Column(name = "customer_id")
    private Long customerId;

    @NotNull(message = "Doctor Id is required")
    @Column(name = "provider_id")
    private Long providerId;

    @NotNull(message = "Appointment Date is required")
    @FutureOrPresent(message = "Appointment date cannot be in the past")
    @Column(name = "appointment_date")
    private LocalDate appointmentDate;

    @NotNull(message = "Start Time is required")
    @Column(name = "start_time")
    private LocalDateTime startTime;

    @NotNull(message = "End Time is required")
    @Column(name = "end_time")
    private LocalDateTime endTime;

    @NotBlank(message = "Status is required")
    @Column(name = "status")
    private String status;

    @NotBlank(message = "Appointment Type is required")
    @Column(name = "appointment_type")
    private String appointmentType;

    @NotBlank(message = "Location is required")
    @Column(name = "location")
    private String location;

    @NotBlank(message = "Reason For Visit is required")
    @Column(name = "reason_for_visit")
    private String reasonForVisit;

    @Column(name = "notes")
    private String notes;

    @NotNull(message = "Hospital Id is required")
    @Column(name = "hospital_id")
    private Long hospitalId;
}