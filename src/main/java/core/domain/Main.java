package core.domain;

import core.domain.Stop;
import shared.Mode;
import core.port.StopRepository;
import core.usecases.StopService;
import infrastructure.db.MockStopRepository;

import core.domain.Alert;
import core.domain.AlertCategory;
import core.domain.AlertSeverity;
import core.domain.AlertSubscription;
import core.usecases.AlertService;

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
    
    }
}
