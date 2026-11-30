package com.novalis.orchestrator_service.dto;

import lombok.Data;

@Data
public class PatientResponse {

    private Long patientId;
    private String patientName;
    private String email;
    private Integer age;
    private String gender;
    private String phoneNumber;
    private String address;

}
