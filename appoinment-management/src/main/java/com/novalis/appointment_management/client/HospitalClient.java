package com.novalis.appointment_management.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "HOSPITAL-MANAGEMENT")
public interface HospitalClient {

    @GetMapping("/api/hospitals/{id}")
    Object getHospitalById(@PathVariable("id") Long id);
}