package com.novalis.orchestrator_service.dto;

import lombok.Data;

@Data
public class PatientServiceResponse {

    private String message;
    private PatientResponse data;

}