package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI employeeAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Employee Management API")
                        .description("Spring Boot REST API for Employee CRUD Operations")
                        .version("1.0.0"));
    }
}
