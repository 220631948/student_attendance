package com.schoolattendance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.Instant;

/**
 * Main application entry point demonstrating Java 26 idioms.
 */
@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @RestController
    static class HealthController {
        
        /**
         * Simple health check endpoint.
         * Returns a JSON object with status and current ISO8601 timestamp.
         */
        @GetMapping("/api/health")
        public HealthResponse getHealth() {
            var now = Instant.now().toString();
            return new HealthResponse("UP", now);
        }
    }

    /**
     * Record representing the health response.
     * Records are a staple of modern, concise Java.
     */
    public record HealthResponse(String status, String time) {}

    /**
     * CORS Configuration for integration with frontend environments.
     */
    @Bean
    public WebMvcConfigurer corsMapping() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                // Configurable CORS policy allowing requests from frontend dev server
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:8081")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
                
                // TODO: Wire real business services (e.g. ScholarshipService, AttendanceService) here
            }
        };
    }
}
