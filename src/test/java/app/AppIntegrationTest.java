package app;
import core.usecases.AlertService;
import core.usecases.FilterService;
import core.usecases.JourneyService;
import core.domain.*;
import core.dto.JourneyRequest;
import shared.Mode;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

public class AppIntegrationTest {

    public static void main(String[] args) {

        System.out.println("=== COLLECTIVE TRANSPORT APP INTEGRATION TEST ===");

        // Stops
        Stop stopA = new Stop("1", "Campus A", "North Zone");
        Stop stopB = new Stop("2", "Campus B", "Central Zone");
        Stop stopC = new Stop("3", "Downtown", "City Center");

        System.out.println("\n--- Stops ---");
        System.out.printf("%s (%s)%n", stopA.getName(), stopA.getLocation());
        System.out.printf("%s (%s)%n", stopB.getName(), stopB.getLocation());
        System.out.printf("%s (%s)%n", stopC.getName(), stopC.getLocation());

        // Departures
        List<Departure> allDepartures = List.of(
                new Departure(Mode.BUS, "31", "Campus B",
                        LocalDateTime.of(2025, 10, 25, 8, 30), 2),
                new Departure(Mode.METRO, "M2", "Downtown",
                        LocalDateTime.of(2025, 10, 25, 9, 0), 0),
                new Departure(Mode.TRAM, "T1", "Old Town",
                        LocalDateTime.of(2025, 10, 25, 9, 15), 5)
        );

        System.out.println("\n--- All Departures ---");
        allDepartures.forEach(d ->
                System.out.println(d.getMode() + " line " + d.getLine() + " → " + d.getDestination()));

        //  FilterService demonstration
        FilterSettings allAllowed = FilterSettings.allOn();
        FilterSettings busOnly = allAllowed.withAllowed(EnumSet.of(Mode.BUS));

        List<Departure> filteredDeps = FilterService.filterDepartures(allDepartures, busOnly);

        System.out.println("\n--- Filtered Departures (BUS only) ---");
        filteredDeps.forEach(d ->
                System.out.println(d.getMode() + " line " + d.getLine()));

        List<Leg> legs = List.of(
                new Leg(Mode.BUS, stopA.getName(), stopB.getName(), 10),
                new Leg(Mode.METRO, stopB.getName(), stopC.getName(), 15)
        );

        itinerary trip = new itinerary(
                "1", stopA.getId(), stopC.getId(),
                LocalDateTime.of(2025, 10, 25, 8, 30),
                LocalDateTime.of(2025, 10, 25, 9, 45),
                Duration.ofMinutes(75),
                legs,
                3900,
                List.of(Mode.BUS, Mode.METRO)
        );

        System.out.println("\n--- Itinerary ---");
        System.out.println("From: " + trip.getFromStopId() + " → To: " + trip.getToStopId());
        System.out.println("Departs: " + trip.getDepartureTime());
        System.out.println("Arrives: " + trip.getArrivalTime());
        System.out.println("Duration: " + trip.getTotalDuration().toMinutes() + " min");
        System.out.println("Price: " + (trip.getTotalPriceInCents() / 100.0) + " NOK");
        System.out.println("Modes: " + trip.getPrimaryModes());

        //  AlertService

        System.out.println("\n--- AlertService Demo ---");

        Alert alert1 = new Alert(
            "1", 
        AlertCategory.DELAY,
         AlertSeverity.MEDIUM,
         "Bus 31 delayed due to traffic",
          LocalDateTime.of(2025, 10, 25, 8, 15),
          List.of(Mode.BUS),
          "31",
          "2",
          "Oslo"
       );
       Alert alert2 = new Alert(
                "2",
                AlertCategory.CANCELLATION,
                AlertSeverity.HIGH,
                "Metro line M2 closed for maintenance",
                LocalDateTime.of(2025, 10, 25, 8, 45),
                List.of(Mode.METRO),
                "M2",
                "3",
                "Oslo"
       );
        List<Alert> alerts = List.of(alert1, alert2);

       AlertSubscription sub = new AlertSubscription(
                EnumSet.of(Mode.BUS),          // modes user wants alerts for
                List.of("31"),                 // lines user follows
                List.of("2")                   // stops user follows
        );

         AlertService alertService = new AlertService();
        List<Alert> filteredAlerts =
                alertService.filterAlertsForUser(alerts, sub, busOnly.getAllowedModes());

        System.out.println("Total alerts: " + alerts.size());
        System.out.println("Filtered alerts: " + filteredAlerts.size());
        for (Alert a : filteredAlerts) {
            System.out.println("Alert ID " + a.getId() + " (" + a.getCategory() + ", " + a.getSeverity() + "): "
                    + a.getMessage());
        }

        // JourneyService
        JourneyRequest request = new JourneyRequest("1", "3",
                LocalDateTime.of(2025, 10, 25, 9, 45));

        JourneyService journeyService = new JourneyService();
        List<Journey> foundJourneys = journeyService.findJourneys(request, allAllowed);

        System.out.println("\n--- JourneyService Demo ---");
        System.out.println("Total mock journeys: " + foundJourneys.size());
        for (Journey j : foundJourneys) {
            System.out.println(j);
        }

        // Favorite
        Favorite fav1 = new Favorite("Morning Route to Campus");
        System.out.println("\n--- Favorite Demo ---");
        System.out.println("Created favorite: " + fav1.getName());
        fav1.setName("Morning BUS 31 Route");
        System.out.println("Updated favorite: " + fav1.getName());

        // Student profile
        System.out.println("\n--- Student Profile Demo ---");
        Studentprofile student = new Studentprofile("OsloMet", "ST123456", true);
        System.out.println("Institution: " + student.getInstitution());
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Has discount: " + student.isHasDiscount());

        double basePrice = trip.getTotalPriceInCents() / 100.0;
        if (student.isHasDiscount()) {
            double discounted = basePrice * 0.8;
            System.out.println("Discounted journey price: " + discounted + " NOK");
        } else {
            System.out.println("No discount applied. Price: " + basePrice + " NOK");
        }

        System.out.println("\n=== TEST COMPLETED SUCCESSFULLY ===");
    }
}
