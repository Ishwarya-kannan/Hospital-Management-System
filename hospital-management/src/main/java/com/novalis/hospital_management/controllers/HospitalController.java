package com.novalis.hospital_management.controllers;
import com.novalis.hospital_management.exception.HospitalNotFoundException;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import com.novalis.hospital_management.entity.Hospital;
import com.novalis.hospital_management.models.HospitalResponse;
import com.novalis.hospital_management.services.HospitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;
@RestController
@RequestMapping("/api/hospitals")
@RequiredArgsConstructor
public class HospitalController {

    private final HospitalService service;

    @PostMapping
    public HospitalResponse saveHospital(@Valid @RequestBody Hospital hospital) {

        return HospitalResponse.builder()
                .message("Hospital Created Successfully")
                .data(service.saveHospital(hospital))
                .build();
    }

    @GetMapping
    public HospitalResponse getAllHospitals() {

        return HospitalResponse.builder()
                .message("Hospital List")
                .data(service.getAllHospitals())
                .build();
    }
    @GetMapping("/test")
    public String test() {
        throw new HospitalNotFoundException("Testing Exception");
    }

    @GetMapping("/{id}")
    public HospitalResponse getHospital(@PathVariable Long id) {

        return HospitalResponse.builder()
                .message("Hospital Details")
                .data(service.getHospitalById(id))
                .build();
    }

    @PutMapping("/{id}")
    public HospitalResponse updateHospital(@PathVariable Long id,
                                           @Valid@RequestBody Hospital hospital) {

        return HospitalResponse.builder()
                .message("Hospital Updated Successfully")
                .data(service.updateHospital(id, hospital))
                .build();
    }

    @DeleteMapping("/{id}")
    public HospitalResponse deleteHospital(@PathVariable Long id) {

        service.deleteHospital(id);

        return HospitalResponse.builder()
                .message("Hospital Deleted Successfully")
                .data(null)
                .build();
    }
    @GetMapping("/page")
    public Page<Hospital> getHospitals(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "hospitalId") String sortBy,
            @RequestParam(required = false) String search) {

        return service.getHospitals(
                page,
                size,
                sortBy,
                search);
    }
}