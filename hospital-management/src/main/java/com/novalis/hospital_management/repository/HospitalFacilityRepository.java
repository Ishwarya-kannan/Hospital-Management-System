package com.novalis.hospital_management.repository;

import com.novalis.hospital_management.entity.HospitalFacility;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalFacilityRepository extends JpaRepository<HospitalFacility, Long> {

}