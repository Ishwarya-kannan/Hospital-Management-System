package com.novalis.patient_management.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class HospitalClient {

    private final WebClient.Builder webClientBuilder;

    public HospitalClient(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    public Object getHospitalById(Long hospitalId) {

        return webClientBuilder.build()
                .get()
                .uri("http://HOSPITAL-MANAGEMENT/api/hospitals/" + hospitalId)
                .retrieve()
                .bodyToMono(Object.class)
                .block();
    }
}