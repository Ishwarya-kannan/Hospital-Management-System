package com.novalis.hospital_management.serviceimpl;

import com.novalis.hospital_management.entity.HospitalFacility;
import com.novalis.hospital_management.repository.HospitalFacilityRepository;
import com.novalis.hospital_management.services.HospitalFacilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import com.novalis.hospital_management.repository.HospitalRepository;
import com.novalis.hospital_management.exception.HospitalNotFoundException;
@Service
@RequiredArgsConstructor
public class HospitalFacilityServiceImpl implements HospitalFacilityService {

    private final HospitalFacilityRepository repository;
    private final HospitalRepository hospitalRepository;
    @Override
    public HospitalFacility saveFacility(HospitalFacility facility) {

        if (!hospitalRepository.existsById(facility.getHospitalId())) {
            throw new HospitalNotFoundException(facility.getHospitalId());
        }

        return repository.save(facility);
    }
    @Override
    public List<HospitalFacility> getAllFacilities() {
        return repository.findAll();
    }

    @Override
    public HospitalFacility getFacilityById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public HospitalFacility updateFacility(Long id, HospitalFacility facility) {

        HospitalFacility existing = repository.findById(id)
                .orElseThrow();

        if (!hospitalRepository.existsById(facility.getHospitalId())) {
            throw new HospitalNotFoundException(facility.getHospitalId());
        }

        existing.setHospitalId(facility.getHospitalId());
        existing.setFacilityName(facility.getFacilityName());
        existing.setFacilityType(facility.getFacilityType());
        existing.setDescription(facility.getDescription());
        existing.setFloorNumber(facility.getFloorNumber());
        existing.setRoomCount(facility.getRoomCount());
        existing.setStatus(facility.getStatus());

        return repository.save(existing);
    }
    @Override
    public void deleteFacility(Long id) {
        repository.deleteById(id);
    }
}