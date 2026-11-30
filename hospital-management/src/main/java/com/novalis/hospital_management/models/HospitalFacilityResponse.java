package com.novalis.hospital_management.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalFacilityResponse {

    private String message;
    private Object data;
}