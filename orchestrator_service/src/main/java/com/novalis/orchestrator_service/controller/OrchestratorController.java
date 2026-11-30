package com.novalis.orchestrator_service.controller;

import com.novalis.orchestrator_service.dto.FullAppointmentResponse;
import com.novalis.orchestrator_service.service.OrchestratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/orchestrator")
@RequiredArgsConstructor
public class OrchestratorController {

    private final OrchestratorService orchestratorService;

    @GetMapping("/{appointmentId}/{patientId}/{doctorId}/{hospitalId}")
    public Mono<FullAppointmentResponse> getAppointmentDetails(

            @PathVariable UUID appointmentId,
            @PathVariable Long patientId,
            @PathVariable Long doctorId,
            @PathVariable Long hospitalId) {

        return orchestratorService.getAppointmentDetails(
                appointmentId,
                patientId,
                doctorId,
                hospitalId);
    }
}