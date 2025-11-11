package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication(scanBasePackages = {
    "api",  // REST API-Kontrollere
    "core", // domenemodeller, usecases
    "infrastructure", // repositorier og adaptere
    "shared" // enums og hjelpestrukturer
})

public class TransportApp {

    public static void main(String[] args) {
        SpringApplication.run(TransportApp.class, args);
    }
}
