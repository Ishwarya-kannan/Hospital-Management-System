package com.novalis.hospital_management.services;

import com.novalis.hospital_management.entity.Hospital;

import java.util.List;
import org.springframework.data.domain.Page;
public interface HospitalService {

    Hospital saveHospital(Hospital hospital);

    List<Hospital> getAllHospitals();

    Hospital getHospitalById(Long id);

    Hospital updateHospital(Long id, Hospital hospital);

    void deleteHospital(Long id);
    Page<Hospital> getHospitals(
            int page,
            int size,
            String sortBy,
            String search);
}