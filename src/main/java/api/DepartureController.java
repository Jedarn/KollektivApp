package api;

import core.domain.Departure;
import core.port.DepartureRepository;
import core.port.StopRepository;
import core.usecases.DeparturesService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/departures")
public class DepartureController {

    private final DeparturesService departuresService;

    // Spring injiserer adaptere som implementerer portene
    public DepartureController(DepartureRepository departureRepository,
                               StopRepository stopRepository) {
        this.departuresService = new DeparturesService(departureRepository, stopRepository);
    }

    @GetMapping("/{stopId}")
    public List<Departure> getDepartures(@PathVariable String stopId,
                                         @RequestParam(name = "limit", defaultValue = "10") int limit) {
        var now = LocalDateTime.now();
        return departuresService.getUpcomingDeparturesForStop(stopId, now, limit);
    }
}
