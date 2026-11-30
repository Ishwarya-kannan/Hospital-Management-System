package com.novalis.hospital_management.repository;

import com.novalis.hospital_management.entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Long> {

    boolean existsByHospitalCode(String hospitalCode);

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);
    Page<Hospital> findByHospitalNameContainingIgnoreCase(String hospitalName, Pageable pageable);

    Page<Hospital> findAll(Pageable pageable);
}