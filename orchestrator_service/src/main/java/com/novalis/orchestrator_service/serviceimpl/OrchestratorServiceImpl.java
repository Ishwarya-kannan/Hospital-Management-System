package com.novalis.orchestrator_service.serviceimpl;
import com.novalis.orchestrator_service.exception.AppointmentNotFoundException;
import com.novalis.orchestrator_service.dto.*;
import com.novalis.orchestrator_service.service.OrchestratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import com.novalis.orchestrator_service.dto.AppointmentResponse;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrchestratorServiceImpl implements OrchestratorService {

    private final WebClient.Builder webClientBuilder;

    @Override
    public Mono<FullAppointmentResponse> getAppointmentDetails(
            UUID appointmentId,
            Long patientId,
            Long doctorId,
            Long hospitalId) {

        Mono<PatientServiceResponse> patientMono =
                webClientBuilder.build()
                        .get()
                        .uri("http://PATIENT-SERVICE/api/patients/{id}", patientId)
                        .retrieve()
                        .bodyToMono(PatientServiceResponse.class);

        Mono<DoctorServiceResponse> doctorMono =
                webClientBuilder.build()
                        .get()
                        .uri("http://DOCTOR-MANAGEMENT/api/doctors/{id}", doctorId)
                        .retrieve()
                        .bodyToMono(DoctorServiceResponse.class);

        Mono<HospitalServiceResponse> hospitalMono =
                webClientBuilder.build()
                        .get()
                        .uri("http://HOSPITAL-MANAGEMENT/api/hospitals/{id}", hospitalId)
                        .retrieve()
                        .bodyToMono(HospitalServiceResponse.class);
        Mono<AppointmentResponse> appointmentMono =
                webClientBuilder.build()
                        .get()
                        .uri("http://APPOINTMENT-MANAGEMENT/api/appointments/{id}", appointmentId)
                        .retrieve()
                        .bodyToMono(AppointmentResponse.class)
                        .onErrorResume(org.springframework.web.reactive.function.client.WebClientResponseException.NotFound.class,
                                ex -> Mono.error(new AppointmentNotFoundException("Appointment not found")));

        return Mono.zip(patientMono, doctorMono, hospitalMono, appointmentMono)
                .map(tuple -> {

                    PatientServiceResponse patient = tuple.getT1();
                    DoctorServiceResponse doctor = tuple.getT2();
                    HospitalServiceResponse hospital = tuple.getT3();
                    AppointmentResponse appointment = tuple.getT4();

                    FullAppointmentResponse response = new FullAppointmentResponse();

                    response.setPatient(patient.getData());
                    response.setDoctor(doctor.getData());
                    response.setHospital(hospital.getData());
                    response.setAppointment(appointment);

                    return response;
                });
    }
}