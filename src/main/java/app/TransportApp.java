package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import infrastructure.db.H2DatabaseInitializer;
import infrastructure.google.GoogleCalendarConfig;


@SpringBootApplication(scanBasePackages = {
    "app",            // Spring Boot-klasser og API-kontrollere
    "api",            // API-kontrollere under egen pakke
    "core",           // domenemodeller og usecases
    "infrastructure", // repositorier og adaptere
    "shared", // enums og hjelpestrukturer
    "app"
})

public class TransportApp {

    public static void main(String[] args) {
        H2DatabaseInitializer.init();

        try {
            GoogleCalendarConfig.getCalendarService(); // Initialiser Google Calendar Service
        } catch (Exception e) {
            System.err.println("Warning: Could not initialize Google Calendar service: " + e.getMessage());
            e.printStackTrace();
        }

        SpringApplication.run(TransportApp.class, args);
    }
}
