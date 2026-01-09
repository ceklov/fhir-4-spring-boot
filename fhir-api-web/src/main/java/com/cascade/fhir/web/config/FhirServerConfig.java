package com.cascade.fhir.web.config;

import com.cascade.fhir.web.servlet.FhirRestfulServer;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FhirServerConfig {

    @Bean
    public ServletRegistrationBean<FhirRestfulServer> fhirServletRegistrationBean(FhirRestfulServer fhirRestfulServer) {
        return new ServletRegistrationBean<>(fhirRestfulServer, "/fhir/*");
    }
}
