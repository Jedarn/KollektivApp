package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import infrastructure.db.H2DatabaseInitializer;


@SpringBootApplication(scanBasePackages = {
    "app",            // Spring Boot-klasser og API-kontrollere
    "api",            // API-kontrollere under egen pakke
    "core",           // domenemodeller og usecases
    "infrastructure", // repositorier og adaptere
    "shared"          // enums og hjelpestrukturer
})

public class TransportApp {

    public static void main(String[] args) {
        H2DatabaseInitializer.init();
        SpringApplication.run(TransportApp.class, args);
    }
}
