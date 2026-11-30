package com.novalis.orchestrator_service.dto;

import lombok.Data;

@Data
public class DoctorResponse {

    private Long doctorId;
    private String doctorName;
    private String specialization;
    private String phoneNumber;
    private String email;
    private String department;

}