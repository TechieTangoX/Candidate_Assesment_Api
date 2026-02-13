package com.example.assessment.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI assessmentOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Candidate Assessment API")
                        .description("Spring Boot REST API for Candidate Assessment System")
                        .version("1.0.0"));
    }
}
