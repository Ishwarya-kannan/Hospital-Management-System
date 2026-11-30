package com.novalis.hospital_management.services;

import com.novalis.hospital_management.entity.HospitalFacility;

import java.util.List;

public interface HospitalFacilityService {

    HospitalFacility saveFacility(HospitalFacility facility);

    List<HospitalFacility> getAllFacilities();

    HospitalFacility getFacilityById(Long id);

    HospitalFacility updateFacility(Long id, HospitalFacility facility);

    void deleteFacility(Long id);
}