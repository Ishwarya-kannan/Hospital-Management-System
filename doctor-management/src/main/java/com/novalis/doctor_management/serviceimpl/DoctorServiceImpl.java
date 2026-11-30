package com.novalis.doctor_management.serviceimpl;
import com.novalis.doctor_management.entity.Doctor;
import com.novalis.doctor_management.exception.DoctorNotFoundException;
import com.novalis.doctor_management.repository.DoctorRepository;
import com.novalis.doctor_management.services.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import com.novalis.doctor_management.exception.DuplicateDoctorException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import com.novalis.doctor_management.client.HospitalClient;
import org.springframework.web.reactive.function.client.WebClient;
import lombok.RequiredArgsConstructor;
import com.novalis.doctor_management.client.HospitalClient;
@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository repository;
    private final HospitalClient hospitalClient;
    private final WebClient.Builder webClientBuilder;
    @Override
    public Doctor saveDoctor(Doctor doctor) {

        if(repository.existsByEmail(doctor.getEmail())){
            throw new DuplicateDoctorException("Email already exists");
        }

        if(repository.existsByPhoneNumber(doctor.getPhoneNumber())){
            throw new DuplicateDoctorException("Phone Number already exists");
        }
        webClientBuilder.build()
                .get()
                .uri("http://HOSPITAL-MANAGEMENT/api/hospitals/" + doctor.getHospitalId())
                .retrieve()
                .bodyToMono(Object.class)
                .block();
        hospitalClient.getHospitalById(doctor.getHospitalId());
        return repository.save(doctor);
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return repository.findAll();
    }

    @Override
    public Page<Doctor> getDoctors(Pageable pageable) {
        return repository.findAll(pageable);
    }
    @Override
    public Doctor getDoctorById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException(id));
    }

    @Override
    public Doctor updateDoctor(Long id, Doctor doctor) {

        Doctor d = repository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException(id));
        webClientBuilder.build()
                .get()
                .uri("http://HOSPITAL-MANAGEMENT/api/hospitals/" + doctor.getHospitalId())
                .retrieve()
                .bodyToMono(Object.class)
                .block();
        d.setHospitalId(doctor.getHospitalId());
        d.setDoctorName(doctor.getDoctorName());
        d.setSpecialization(doctor.getSpecialization());
        d.setPhoneNumber(doctor.getPhoneNumber());
        d.setEmail(doctor.getEmail());
        d.setDepartment(doctor.getDepartment());
        d.setHospitalId(doctor.getHospitalId());
        if(!d.getEmail().equals(doctor.getEmail())
                && repository.existsByEmail(doctor.getEmail())){

            throw new DuplicateDoctorException("Email already exists");
        }

        if(!d.getPhoneNumber().equals(doctor.getPhoneNumber())
                && repository.existsByPhoneNumber(doctor.getPhoneNumber())){

            throw new DuplicateDoctorException("Phone Number already exists");
        }
        hospitalClient.getHospitalById(doctor.getHospitalId());
        return repository.save(d);
    }

    @Override
    public void deleteDoctor(Long id) {
        Doctor doctor = repository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException(id));

        repository.delete(doctor);
    }
    @Override
    public List<Doctor> getDoctors(Sort sort) {
        return repository.findAll(sort);
    }
    @Override
    public List<Doctor> searchByDoctorName(String doctorName) {
        return repository.findByDoctorNameContainingIgnoreCase(doctorName);
    }

    @Override
    public List<Doctor> searchByDepartment(String department) {
        return repository.findByDepartmentContainingIgnoreCase(department);
    }

    @Override
    public List<Doctor> searchBySpecialization(String specialization) {
        return repository.findBySpecializationContainingIgnoreCase(specialization);
    }
    @Override
    public List<Doctor> filterDoctors(String department,
                                      String specialization) {

        return repository
                .findByDepartmentContainingIgnoreCaseAndSpecializationContainingIgnoreCase(
                        department,
                        specialization
                );
    }
}