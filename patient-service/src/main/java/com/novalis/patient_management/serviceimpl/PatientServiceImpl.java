package com.novalis.patient_management.serviceimpl;
import com.novalis.patient_management.customexception.PatientNotFoundException;
import com.novalis.patient_management.entity.Patient;
import com.novalis.patient_management.repository.PatientRepository;
import com.novalis.patient_management.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import com.novalis.patient_management.customexception.DuplicatePatientException;
import com.novalis.patient_management.client.HospitalClient;
@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;
    private final HospitalClient hospitalClient;
    @Override
    public Patient savePatient(Patient patient) {

        if(repository.existsByEmail(patient.getEmail())){
            throw new DuplicatePatientException(patient.getEmail());
        }

        hospitalClient.getHospitalById(patient.getHospitalId());


        return repository.save(patient);
    }
    @Override
    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    @Override
    public Patient getPatientById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));
    }
    @Override
    public Patient updatePatient(Long id, Patient patient) {

        Patient p = repository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));
        p.setPatientName(patient.getPatientName());
        p.setAge(patient.getAge());
        p.setGender(patient.getGender());
        p.setPhoneNumber(patient.getPhoneNumber());
        p.setAddress(patient.getAddress());
        p.setEmail(patient.getEmail());
        p.setHospitalId(patient.getHospitalId());
        hospitalClient.getHospitalById(patient.getHospitalId());
        return repository.save(p);
    }
    @Override
    public void deletePatient(Long id) {

        Patient patient = repository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));

        repository.delete(patient);
    }
}