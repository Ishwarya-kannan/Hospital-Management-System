package com.novalis.doctor_management.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI doctorOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Doctor Management API")
                        .description("Hospital Management System - Doctor Service")
                        .version("1.0"))
                .externalDocs(new ExternalDocumentation()
                        .description("Hospital Management Documentation"));
    }
}