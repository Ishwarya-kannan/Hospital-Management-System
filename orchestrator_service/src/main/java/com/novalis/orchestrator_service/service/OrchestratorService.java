package com.novalis.orchestrator_service.service;


import com.novalis.orchestrator_service.dto.FullAppointmentResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface OrchestratorService {

    Mono<FullAppointmentResponse> getAppointmentDetails(
            UUID appointmentId,
            Long patientId,
            Long doctorId,
            Long hospitalId);
}