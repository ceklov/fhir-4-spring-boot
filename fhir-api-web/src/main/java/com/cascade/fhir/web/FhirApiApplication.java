package com.cascade.fhir.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.cascade.fhir")
@EnableJpaRepositories(basePackages = "com.cascade.fhir.core.repository")
@EntityScan(basePackages = "com.cascade.fhir.core.entity")
public class FhirApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FhirApiApplication.class, args);
    }

}
