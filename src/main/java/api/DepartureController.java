package api;

import core.domain.Departure;
import core.usecases.DeparturesService;
import core.port.DepartureRepository;
import core.port.StopRepository;
import core.usecases.StopService;
import infrastructure.db.H2DatabaseInitializer;
import infrastructure.db.H2DepartureRepository;
import infrastructure.db.H2StopRepository;
import org.springframework.web.bind.annotation.*;
import shared.Mode;

import java.time.LocalDateTime;
import java.util.List;


/**
En enkel mock-endepunkt for avganger, brukt til testing uten eksterne datakilder.
 */

@RestController
@RequestMapping("/api/departures")
public class DepartureController {

    private final StopService stopService;
    private final DeparturesService departuresService;

    public DepartureController() {
        H2DatabaseInitializer.init();
        StopRepository stopRepo = new H2StopRepository();
        DepartureRepository depRepo = new H2DepartureRepository();
        this.stopService = new StopService(stopRepo, depRepo);
        this.departuresService = new DeparturesService();
    }

    // data fra H2 (bruker StopService + repo)
    @GetMapping("/{stopId}")
    public List<Departure> getByStop(@PathVariable String stopId) {
        return stopService.getDeparturesForStop(stopId);
    }

    // mock-data for rask testing
    @GetMapping("/mock/{stopId}")
    public List<Departure> getMock(@PathVariable String stopId) {
        var now = LocalDateTime.now();
        var departures = List.of(
            new Departure(Mode.BUS,  "TRIP:31-OSL", "31", "Jernbanetorget", now.plusMinutes(3), 0),
            new Departure(Mode.TRAM, "TRIP:T12-OSL", "12", "Majorstuen",   now.plusMinutes(7), 1),
            new Departure(Mode.METRO,"TRIP:M2-OSL",  "M2", "Sentrum",      now.plusMinutes(15),0)
        );
        return departuresService.getUpcomingDepartures(departures, now);
    }
}