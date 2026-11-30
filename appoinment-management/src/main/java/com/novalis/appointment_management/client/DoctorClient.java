package com.novalis.appointment_management.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "DOCTOR-MANAGEMENT")
public interface DoctorClient {

    @GetMapping("/api/doctors/{id}")
    Object getDoctorById(@PathVariable("id") Long id);
}