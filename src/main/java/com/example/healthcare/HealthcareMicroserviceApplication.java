package com.example.healthcare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HealthcareMicroserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(HealthcareMicroserviceApplication.class, args);
        System.out.println("Healthcare Microservice is running...");
    }
}
