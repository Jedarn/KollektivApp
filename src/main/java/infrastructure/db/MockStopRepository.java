package infrastructure.db;

import core.domain.Stop;
import core.port.StopRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;


public class MockStopRepository implements StopRepository {

    // enkel mock database med noen stopp
    
    private final Map<String, Stop> stops = Map.of(
        "STOP:OSLO-S", new Stop("STOP:OSLO-S", "Oslo S", "Oslo sentrum"),
        "STOP:NYDALEN", new Stop("STOP:NYDALEN", "Nydalen", "Oslo"),
        "STOP:CAMPUS", new Stop("STOP:CAMPUS", "Campus", "Oslo University"),
        "STOP:BUSS", new Stop("STOP:BUSS", "Bussterminalen", "Oslo sentrum")
    );

    @Override
    public Optional<Stop> findById(String id) {
        return Optional.ofNullable(stops.get(id));
    }

    @Override
    public List<Stop> findAll() {
        return List.copyOf(stops.values());
    }

}
