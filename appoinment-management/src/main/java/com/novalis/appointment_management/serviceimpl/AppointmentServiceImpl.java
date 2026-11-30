package com.novalis.appointment_management.serviceimpl;
import java.util.UUID;
import com.novalis.appointment_management.client.DoctorClient;
import com.novalis.appointment_management.client.PatientClient;
import com.novalis.appointment_management.client.HospitalClient;
import com.novalis.appointment_management.entity.Appointment;
import com.novalis.appointment_management.models.AppointmentResponse;
import com.novalis.appointment_management.repository.AppointmentRepository;
import com.novalis.appointment_management.services.AppointmentService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import com.novalis.appointment_management.exception.AppointmentNotFoundException;
@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorClient doctorClient;
    private final PatientClient patientClient;
    private final HospitalClient hospitalClient;

    @Override
    public List<AppointmentResponse> getAllAppointments() {

        return appointmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private AppointmentResponse mapToResponse(Appointment appointment) {

        AppointmentResponse response = new AppointmentResponse();

        response.setAppointmentId(appointment.getAppointmentId());
        response.setCustomerId(appointment.getCustomerId());
        response.setProviderId(appointment.getProviderId());
        response.setAppointmentDate(appointment.getAppointmentDate());
        response.setStartTime(appointment.getStartTime());
        response.setEndTime(appointment.getEndTime());
        response.setStatus(appointment.getStatus());
        response.setAppointmentType(appointment.getAppointmentType());
        response.setLocation(appointment.getLocation());
        response.setReasonForVisit(appointment.getReasonForVisit());
        response.setNotes(appointment.getNotes());
        response.setHospitalId(appointment.getHospitalId());


        return response;
    }
    @Override
    public AppointmentResponse saveAppointment(Appointment appointment) {

        // Patient validation
        patientClient.getPatientById(appointment.getCustomerId());

        // Doctor validation
        doctorClient.getDoctorById(appointment.getProviderId());

        // Hospital validation (hospitalId irundha mattum)
        hospitalClient.getHospitalById(appointment.getHospitalId());

        // UUID generate
        if (appointment.getAppointmentId() == null) {
            appointment.setAppointmentId(UUID.randomUUID());
        }

        Appointment savedAppointment = appointmentRepository.save(appointment);

        return mapToResponse(savedAppointment);
    }
    @Override
    public AppointmentResponse getAppointmentById(UUID id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new AppointmentNotFoundException(id));

        return mapToResponse(appointment);
    }
    @Override
    public AppointmentResponse updateAppointment(UUID id, Appointment appointment) {

        Appointment existing = appointmentRepository.findById(id)
                .orElseThrow(() -> new AppointmentNotFoundException(id));

        // Validate Patient
        patientClient.getPatientById(appointment.getCustomerId());

        // Validate Doctor
        doctorClient.getDoctorById(appointment.getProviderId());

        // Validate Hospital
        hospitalClient.getHospitalById(appointment.getHospitalId());

        existing.setCustomerId(appointment.getCustomerId());
        existing.setProviderId(appointment.getProviderId());
        existing.setAppointmentDate(appointment.getAppointmentDate());
        existing.setStartTime(appointment.getStartTime());
        existing.setEndTime(appointment.getEndTime());
        existing.setStatus(appointment.getStatus());
        existing.setAppointmentType(appointment.getAppointmentType());
        existing.setLocation(appointment.getLocation());
        existing.setReasonForVisit(appointment.getReasonForVisit());
        existing.setNotes(appointment.getNotes());
        existing.setHospitalId(appointment.getHospitalId());

        Appointment updated = appointmentRepository.save(existing);

        return mapToResponse(updated);
    }
    @Override
    public void deleteAppointment(UUID id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new AppointmentNotFoundException(id));

        appointmentRepository.delete(appointment);
    }

}