package app.api;

import core.domain.Stop;
import core.usecases.StopSearchService;
import core.usecases.StopService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 REST endepunkter for oppslag og søk av stoppesteder.
 */

@RestController
@RequestMapping("/api/stops")
public class StopController {

    private final StopService stopService;
    private final StopSearchService stopSearchService;

    public StopController(StopService stopService, StopSearchService stopSearchService) {
        this.stopService = stopService;
        this.stopSearchService = stopSearchService;
    }

    @GetMapping
    public List<Stop> getAllStops() {
        return stopService.getAllStops();
    }

    @GetMapping("/search")
    public List<Stop> searchStops(@RequestParam("name") String query) {
        return stopSearchService.searchStopsByName(query);
    }
}
