package core.domain;

import core.dto.JourneyRequest;
import core.port.StopRepository;
import core.port.out.JourneyRealtimePort;
import core.port.out.JourneyRepository;
import core.usecases.JourneyService;
import core.usecases.StopService;
import core.usecases.AlertService;
import core.domain.Alert;
import core.domain.AlertCategory;
import core.domain.AlertSeverity;
import core.domain.AlertSubscription;
import core.domain.FilterSettings;
import core.domain.JourneySnapshot;
import infrastructure.db.InMemoryJourneyRepository;
import infrastructure.db.MockStopRepository;
import infrastructure.db.SeatAvailabilityMockAdapter;
import infrastructure.realtime.MockJourneyRealtimeAdapter;
import shared.Mode;

import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.List;


public class Main {


    public static void main(String[] args) {

        StopRepository stopRepository = new MockStopRepository();
        StopService stopService = new StopService(stopRepository);

        stopService.getStop("STOP:OSLO-S").ifPresentOrElse(
            stop -> System.out.println("Stopp funnet: " + stop.getName() + " på " + stop.getLocation()),
            () -> System.out.println("Stopp ikke funnet")
        );

        System.out.println("--- Alle stopp: ----");
        for (Stop s : stopService.getAllStops()) {
            System.out.println(s.getId() + " (" + s.getName() + ") - " + s.getLocation());
        }


        


        Alert a = new Alert(
            "1",
            AlertCategory.SERVICE,
            AlertSeverity.INFO,
            "Starter app",
            LocalDateTime.now()
        );
        System.out.println("OK: " + a.getMessage());


        Alert b = new Alert("2", AlertCategory.DELAY, AlertSeverity.MEDIUM, "Buss 31 er forsinket 5 min", LocalDateTime.now(), 
        List.of(shared.Mode.BUS), 
        "31", null, "oslo" );

        Alert c = new Alert("3", AlertCategory.INFO, AlertSeverity.LOW, "Informasjon om vedlikehold", LocalDateTime.now(), 
        List.of(shared.Mode.TRAIN), "R10", null, "Oslo" );
    
        
        AlertSubscription sub = new AlertSubscription( EnumSet.of(Mode.BUS), 
        List.of("31"),
        List.of());

        AlertService alertService = new AlertService();
        var filtered = alertService.filterAlertsForUser(
        List.of(a, b, c), 
        sub,
        EnumSet.of(shared.Mode.BUS)
        );

        System.out.println("Filtrerte varsler for bruker:");
        filtered.forEach(alert ->
            System.out.println(alert.getMessage() + "[" + alert.getSeverity() + "]")
        );

        // JourneyService demo koblet mot mock-realtime og mock "database"
        JourneyRealtimePort realtimePort = new MockJourneyRealtimeAdapter();
        JourneyRepository journeyRepository = new InMemoryJourneyRepository();
        JourneyService journeyService = new JourneyService(
                realtimePort,
                new SeatAvailabilityMockAdapter(),
                journeyRepository
        );

        JourneyRequest journeyRequest = new JourneyRequest(
                "STOP:OSLO-S",
                "STOP:CAMPUS",
                LocalDateTime.now().plusHours(1)
        );

        var filterSettings = FilterSettings.allOn();
        var journeys = journeyService.findJourneys(journeyRequest, filterSettings);
        var cachedSnapshots = journeyService.getCachedSnapshots(journeyRequest);
        System.out.println("\nDemo – reiser med kapasitet:");
        journeys.forEach(journey -> {
            String tripId = journey.getDeparture() != null ? journey.getDeparture().getTripId() : "(ukjent)";
            var seatInfo = cachedSnapshots.stream()
                    .filter(snapshot -> snapshot.tripId().equals(tripId))
                    .findFirst()
                    .flatMap(JourneySnapshot::seatAvailability)
                    .map(sa -> sa.getAvailable() + "/" + sa.getCapacity() + " ledige")
                    .orElse("ingen data");

            System.out.printf("%s -> %s%n", journey, seatInfo);
        });
    
    }
}
