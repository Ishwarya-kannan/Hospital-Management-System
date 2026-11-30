package com.novalis.appointment_management.controllers;

import com.novalis.appointment_management.entity.Appointment;
import com.novalis.appointment_management.models.AppointmentResponse;
import com.novalis.appointment_management.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.novalis.appointment_management.entity.Appointment;
import com.novalis.appointment_management.models.AppointmentResponse;
import com.novalis.appointment_management.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentResponse> saveAppointment(
            @Valid @RequestBody Appointment appointment){

        return ResponseEntity.ok(
                appointmentService.saveAppointment(appointment));
    }

    @GetMapping
    public ResponseEntity<List<AppointmentResponse>> getAllAppointments(){

        return ResponseEntity.ok(
                appointmentService.getAllAppointments());
    }
    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponse> getAppointmentById(
            @PathVariable UUID id){

        return ResponseEntity.ok(
                appointmentService.getAppointmentById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<AppointmentResponse> updateAppointment(
            @PathVariable UUID id,
            @Valid@RequestBody Appointment appointment){

        return ResponseEntity.ok(
                appointmentService.updateAppointment(id, appointment));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAppointment(
           @Valid @PathVariable UUID id){

        appointmentService.deleteAppointment(id);

        return ResponseEntity.ok("Appointment Deleted Successfully");
    }
}