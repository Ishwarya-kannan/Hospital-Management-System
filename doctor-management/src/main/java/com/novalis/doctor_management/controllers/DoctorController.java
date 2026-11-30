package com.novalis.doctor_management.controllers;
import org.springframework.data.domain.Sort;
import com.novalis.doctor_management.entity.Doctor;
import com.novalis.doctor_management.models.DoctorResponse;
import com.novalis.doctor_management.services.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService service;

    @PostMapping
    public DoctorResponse saveDoctor(@Valid @RequestBody Doctor doctor) {

        return DoctorResponse.builder()
                .message("Doctor Created Successfully")
                .data(service.saveDoctor(doctor))
                .build();
    }

    @GetMapping
    public DoctorResponse getAllDoctors() {

        return DoctorResponse.builder()
                .message("Doctor List")
                .data(service.getAllDoctors())
                .build();
    }

    @GetMapping("/{id}")
    public DoctorResponse getDoctor(@PathVariable Long id) {

        return DoctorResponse.builder()
                .message("Doctor Details")
                .data(service.getDoctorById(id))
                .build();
    }
    @GetMapping("/page")
    public DoctorResponse getDoctors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Doctor> doctors = service.getDoctors(pageable);

        return DoctorResponse.builder()
                .message("Doctor Page")
                .data(doctors)
                .build();
    }
    @GetMapping("/sort")
    public DoctorResponse getDoctorsSorted(
            @RequestParam(defaultValue = "doctorName") String field) {

        return DoctorResponse.builder()
                .message("Sorted Doctor List")
                .data(service.getDoctors(Sort.by(field)))
                .build();
    }
    @GetMapping("/search/name")
    public DoctorResponse searchDoctorByName(
            @RequestParam String doctorName){

        return DoctorResponse.builder()
                .message("Doctor Search By Name")
                .data(service.searchByDoctorName(doctorName))
                .build();
    }
    @GetMapping("/search/department")
    public DoctorResponse searchDepartment(
            @RequestParam String department){

        return DoctorResponse.builder()
                .message("Doctor Search By Department")
                .data(service.searchByDepartment(department))
                .build();
    }
    @GetMapping("/search/specialization")
    public DoctorResponse searchSpecialization(
            @RequestParam String specialization){

        return DoctorResponse.builder()
                .message("Doctor Search By Specialization")
                .data(service.searchBySpecialization(specialization))
                .build();
    }
    @GetMapping("/filter")
    public DoctorResponse filterDoctors(

            @RequestParam String department,
            @RequestParam String specialization){

        return DoctorResponse.builder()
                .message("Filtered Doctors")
                .data(service.filterDoctors(department, specialization))
                .build();
    }
    @PutMapping("/{id}")
    public DoctorResponse updateDoctor(@PathVariable Long id,
                                       @Valid @RequestBody Doctor doctor) {

        return DoctorResponse.builder()
                .message("Doctor Updated Successfully")
                .data(service.updateDoctor(id, doctor))
                .build();
    }

    @DeleteMapping("/{id}")
    public DoctorResponse deleteDoctor(@PathVariable Long id) {

        service.deleteDoctor(id);

        return DoctorResponse.builder()
                .message("Doctor Deleted Successfully")
                .data(null)
                .build();
    }
}
