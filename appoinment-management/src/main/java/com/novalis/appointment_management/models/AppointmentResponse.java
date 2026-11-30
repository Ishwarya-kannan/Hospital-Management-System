package com.novalis.appointment_management.models;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class AppointmentResponse {

    private UUID appointmentId;
    private Long customerId;
    private Long providerId;
    private LocalDate appointmentDate;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;
    private String appointmentType;
    private String location;
    private String reasonForVisit;
    private String notes;
    private Long hospitalId;
}
