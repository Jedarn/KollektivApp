package app.api;

import app.providers.MockDepartureProvider;
import core.domain.Departure;
import core.usecases.DeparturesService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

/**
REST-endepunkter for avganger per stopp, inkludert filtrering av kommende avganger.
 */

@RestController
@RequestMapping("/api/departures")
public class DeparturesController {

    private final DeparturesService departuresService;
    private final MockDepartureProvider departureProvider;

    public DeparturesController(DeparturesService departuresService, MockDepartureProvider departureProvider) {
        this.departuresService = departuresService;
        this.departureProvider = departureProvider;
    }

    @GetMapping("/{stopId}")
    public List<Departure> getDepartures(@PathVariable String stopId) {
        List<Departure> rawDepartures = departureProvider.getDeparturesForStop(stopId);
        return departuresService.getUpcomingDepartures(rawDepartures, LocalDateTime.now());
    }
}
