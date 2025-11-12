package api;

import core.domain.Departure;
import core.usecases.DeparturesService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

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
            new Departure(shared.Mode.BUS, "TRIP:31-OSL", "31", "Jernbanetorget", now.plusMinutes(3), 0),
            new Departure(shared.Mode.TRAM, "TRIP:T12-OSL", "12", "Majorstuen", now.plusMinutes(7), 1),
            new Departure(shared.Mode.METRO, "TRIP:M2-OSL", "M2", "Sentrum", now.plusMinutes(15), 0)
        );


        return departuresService.getUpcomingDepartures(departures, now);
    }
    
}
