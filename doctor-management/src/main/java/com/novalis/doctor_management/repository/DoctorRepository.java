package com.novalis.doctor_management.repository;

import com.novalis.doctor_management.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);
    List<Doctor> findByDoctorNameContainingIgnoreCase(String doctorName);

    List<Doctor> findByDepartmentContainingIgnoreCase(String department);

    List<Doctor> findBySpecializationContainingIgnoreCase(String specialization);
    List<Doctor> findByDepartmentContainingIgnoreCaseAndSpecializationContainingIgnoreCase(
            String department,
            String specialization
    );
}