package com.novalis.orchestrator_service.dto;

import lombok.Data;

@Data
public class HospitalResponse {

    private Long hospitalId;
    private String hospitalName;
    private String hospitalCode;
    private String address;
    private String city;
    private String state;
    private String country;
    private String phoneNumber;
    private String email;
    private String status;

}