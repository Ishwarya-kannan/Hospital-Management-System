package com.novalis.hospital_management.controllers;

import com.novalis.hospital_management.entity.HospitalFacility;
import com.novalis.hospital_management.models.HospitalFacilityResponse;
import com.novalis.hospital_management.services.HospitalFacilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/facilities")
@RequiredArgsConstructor
public class HospitalFacilityController {

    private final HospitalFacilityService service;

    @PostMapping
    public HospitalFacilityResponse saveFacility(@RequestBody HospitalFacility facility) {

        return HospitalFacilityResponse.builder()
                .message("Facility Created Successfully")
                .data(service.saveFacility(facility))
                .build();
    }

    @GetMapping
    public HospitalFacilityResponse getAllFacilities() {

        return HospitalFacilityResponse.builder()
                .message("Facility List")
                .data(service.getAllFacilities())
                .build();
    }

    @GetMapping("/{id}")
    public HospitalFacilityResponse getFacilityById(@PathVariable Long id) {

        return HospitalFacilityResponse.builder()
                .message("Facility Details")
                .data(service.getFacilityById(id))
                .build();
    }

    @PutMapping("/{id}")
    public HospitalFacilityResponse updateFacility(@PathVariable Long id,
                                                   @RequestBody HospitalFacility facility) {

        return HospitalFacilityResponse.builder()
                .message("Facility Updated Successfully")
                .data(service.updateFacility(id, facility))
                .build();
    }

    @DeleteMapping("/{id}")
    public HospitalFacilityResponse deleteFacility(@PathVariable Long id) {

        service.deleteFacility(id);

        return HospitalFacilityResponse.builder()
                .message("Facility Deleted Successfully")
                .data(null)
                .build();
    }
}