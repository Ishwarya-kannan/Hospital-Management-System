package com.novalis.doctor_management.services;
import org.springframework.data.domain.Sort;
import com.novalis.doctor_management.entity.Doctor;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
public interface DoctorService {

    Doctor saveDoctor(Doctor doctor);

    List<Doctor> getAllDoctors();

    Doctor getDoctorById(Long id);

    Doctor updateDoctor(Long id, Doctor doctor);

    void deleteDoctor(Long id);
    Page<Doctor> getDoctors(Pageable pageable);
    List<Doctor> getDoctors(Sort sort);
    List<Doctor> searchByDoctorName(String doctorName);

    List<Doctor> searchByDepartment(String department);

    List<Doctor> searchBySpecialization(String specialization);
    List<Doctor> filterDoctors(String department, String specialization);
}