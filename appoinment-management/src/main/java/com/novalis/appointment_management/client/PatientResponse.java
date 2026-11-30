package com.novalis.appointment_management.client;

import lombok.Data;

@Data
public class PatientResponse {

    private String message;
    private Patient data;

    @Data
    public static class Patient {

        private Long patientId;
        private String patientName;
        private String email;
        private Integer age;
        private String gender;
        private String phoneNumber;
        private String address;
    }
}