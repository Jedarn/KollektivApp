package api;

import core.domain.Departure;
import core.usecases.DeparturesService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import shared.Mode;

import java.time.LocalDateTime;
import java.util.List;


/**
En enkel mock-endepunkt for avganger, brukt til testing uten eksterne datakilder.
 */
@RestController
@RequestMapping("/api/departures")
public class DepartureController {

    private final DeparturesService departuresService;


    public DepartureController() {
        this.departuresService = new DeparturesService();

    }


    @GetMapping("/{stopId}")
    public List<Departure> getDepartures(@PathVariable String stopId) {
        var now = LocalDateTime.now();
        var departures = List.of(
            new Departure(Mode.BUS, "TRIP:31-OSL", "B10", "Jernbanetorget", now.plusMinutes(3), 0),
            new Departure(Mode.TRAM, "TRIP:T12-OSL", "T12", "Majorstuen", now.plusMinutes(7), 1),
            new Departure(Mode.METRO, "TRIP:M2-OSL", "M2", "Sentrum", now.plusMinutes(15), 0)
        );


        return departuresService.getUpcomingDepartures(departures, now);
    }
    
}
