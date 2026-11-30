package com.novalis.orchestrator_service.dto;

import lombok.Data;

@Data
public class FullAppointmentResponse {

    private PatientResponse patient;
    private DoctorResponse doctor;
    private HospitalResponse hospital;
    private AppointmentResponse appointment;

}
