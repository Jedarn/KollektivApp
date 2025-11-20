package core.domain;


import shared.Mode;
import core.port.DepartureRepository;
import core.port.StopRepository;
import core.usecases.StopService;
import infrastructure.db.H2DepartureRepository;
import infrastructure.db.H2StopRepository;


import core.usecases.AlertService;

import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.List;


public class Main {


    public static void main(String[] args) {


        StopRepository stopRepo = new H2StopRepository();
        DepartureRepository depRepo = new H2DepartureRepository();

        StopService stopService = new StopService(stopRepo, depRepo);

        stopService.getStop("STOP:OSLO-S").ifPresentOrElse(
            stop -> System.out.println("Stopp funnet: " + stop.getName() + " på " + stop.getLocation()),
            () -> System.out.println("Stopp ikke funnet")
        );




        //hent et stopp

        stopService.getStop("STOP:OSLO-S").ifPresentOrElse(
                stop -> System.out.println("Stopp funnet: " + stop.getName() + " på " + stop.getLocation()),
                () -> System.out.println("Stopp ikke funnet")
        );



        // list stopp
        System.out.println("--- Alle stopp: ----");
        for (Stop s : stopService.getAllStops()) {
            System.out.println(s.getId() + " (" + s.getName() + ") - " + s.getLocation());
        }

      // hent avganger for et stopp
        System.out.println("--- Avganger for STOP:OSLO-S ----");
        stopService.getStopOverview("STOP:OSLO-S").ifPresent(overview -> {
            System.out.println("Stopp: " + overview.stop().getName());
            overview.departures().forEach(d -> {
                String delay = d.getDelayMinutes() > 0 ? " (+" + d.getDelayMinutes() + " min)" : "";
                System.out.println(" - " + d.getLine() + " → " + d.getDestination()
                        + " kl " + d.getPlannedTime() + delay);
    });
});





        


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
