package com.novalis.orchestrator_service.dto;

import lombok.Data;

@Data
public class AppointmentServiceResponse {

    private String message;
    private AppointmentResponse data;

}