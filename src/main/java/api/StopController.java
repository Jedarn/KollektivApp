package api;

import core.domain.Stop;
import core.usecases.StopSearchService;
import core.usecases.StopService;
import infrastructure.db.MockStopRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stops")
public class StopController {
    private final StopService stopService;
    private final StopSearchService stopSearchService;

    public StopController() {

        var stopRepository = new MockStopRepository();
        this.stopService = new StopService(stopRepository);
        this.stopSearchService = new StopSearchService(stopRepository);
    }
    /**Hent alle stop */
    @GetMapping
    public List<Stop> getAllStops() {
        return stopService.getAllStops();
    }

    /** Hent ett stopp etter ID */
    @GetMapping("/{id}")
    public Stop getStopById(@PathVariable String id) {
        return stopService.getStop(id).orElse(null);
    }

    /** Søk etter stopp på navn */
    @GetMapping("/search")
    public List<Stop> searStops(@RequestParam String name) {
        return stopSearchService.searchStopsByName(name);
    }
}
