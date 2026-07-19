package com.darshanease.darshanease.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI darshanEaseOpenAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("DarshanEase API")

                        .description(
                                "DarshanEase is a Temple Darshan Ticket Booking System built using Spring Boot, MongoDB, JWT Authentication, and Swagger."
                        )

                        .version("1.0.0")

                        .contact(new Contact()
                                .name("Neelu Modugula")
                                .email("neelu@example.com")))

                .externalDocs(
                        new ExternalDocumentation()
                                .description("DarshanEase Documentation"));
    }
}