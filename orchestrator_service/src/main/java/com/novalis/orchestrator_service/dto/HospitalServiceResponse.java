package com.novalis.orchestrator_service.dto;

import lombok.Data;

@Data
public class HospitalServiceResponse {

    private String message;
    private HospitalResponse data;

}