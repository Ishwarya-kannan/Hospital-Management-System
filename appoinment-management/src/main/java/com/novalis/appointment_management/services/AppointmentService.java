package com.novalis.appointment_management.services;

import com.novalis.appointment_management.entity.Appointment;
import com.novalis.appointment_management.models.AppointmentResponse;

import java.util.List;
import java.util.UUID;

public interface AppointmentService {

    AppointmentResponse saveAppointment(Appointment appointment);

    List<AppointmentResponse> getAllAppointments();

    AppointmentResponse getAppointmentById(UUID id);

    AppointmentResponse updateAppointment(UUID id, Appointment appointment);

    void deleteAppointment(UUID id);
}