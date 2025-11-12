package api;

import core.domain.Stop;
import core.port.DepartureRepository;
import core.port.StopRepository;
import core.usecases.StopService;
import infrastructure.db.H2DatabaseInitializer;
import infrastructure.db.H2DepartureRepository;
import infrastructure.db.H2StopRepository;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stops")
public class StopController {

    private final StopService stopService;  

    public StopController() {
        H2DatabaseInitializer.init();

        StopRepository stopRepo = new H2StopRepository();
        DepartureRepository depRepo = new H2DepartureRepository();
        this.stopService = new StopService(stopRepo, depRepo); 
    }

    // Liste alle stopp
    @GetMapping
    public List<Stop> getAll() {
        return stopService.getAllStops();
    }

    // Hente ett stopp + avganger
    @GetMapping("/{id}")
    public Object getOne(@PathVariable String id) {
        return stopService.getStopOverview(id).orElse(null);
    }


    @GetMapping("/search")
    public List<Stop> search(@RequestParam String name) {
        return stopService.searchStopsByName(name);
    }
}
