package com.novalis.patient_management.controllers;
import jakarta.validation.Valid;
import com.novalis.patient_management.entity.Patient;
import com.novalis.patient_management.models.PatientResponse;
import com.novalis.patient_management.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService service;

    @PostMapping
    public PatientResponse savePatient(@Valid @RequestBody Patient patient){
        return PatientResponse.builder()
                .message("Patient Created Successfully")
                .data(service.savePatient(patient))
                .build();
    }

    @GetMapping
    public PatientResponse getAllPatients() {

        return PatientResponse.builder()
                .message("Patient List")
                .data(service.getAllPatients())
                .build();
    }

    @GetMapping("/{id}")
    public PatientResponse getPatient(@PathVariable Long id) {

        return PatientResponse.builder()
                .message("Patient Details")
                .data(service.getPatientById(id))
                .build();
    }

    @PutMapping("/{id}")
    public PatientResponse updatePatient(@PathVariable Long id,
                                         @Valid @RequestBody Patient patient) {

        return PatientResponse.builder()
                .message("Patient Updated Successfully")
                .data(service.updatePatient(id, patient))
                .build();
    }

    @DeleteMapping("/{id}")
    public PatientResponse deletePatient(@PathVariable Long id) {

        service.deletePatient(id);

        return PatientResponse.builder()
                .message("Patient Deleted Successfully")
                .data(null)
                .build();

    }
    @GetMapping("/test")
    public String test() {
        throw new RuntimeException("Controller Updated");
    }
    @PostMapping("/check")
    public String check(@Valid @RequestBody Patient patient) {
        return "SUCCESS";
    }
}