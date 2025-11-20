package core.usecases;

import core.domain.Departure;
import core.domain.Stop;
import core.port.DepartureRepository;
import core.port.StopRepository;

import java.util.List;
import java.util.Optional;

/**
 Tjeneste for oppslag av stopp og enkel oversiktsinformasjon.
 */

public class StopService {

    private final StopRepository stopRepository;
    private final DepartureRepository departureRepository;

    public StopService(StopRepository stopRepository, DepartureRepository departureRepository) {
        this.stopRepository = stopRepository;
        this.departureRepository = departureRepository;
    }

    public Optional<Stop> getStop(String stopId) {
        return stopRepository.findById(stopId);
    }

    public List<Stop> getAllStops() {
        return stopRepository.findAll();
    }

    /*  F8: Hent oversikt for ett stopp inkl. avganger. */
    public Optional<StopOverview> getStopOverview(String stopId) {
        Optional<Stop> stopOpt = stopRepository.findById(stopId);
        if (stopOpt.isEmpty()) return Optional.empty();

        List<Departure> departures = departureRepository.findByStopId(stopId);
        return Optional.of(new StopOverview(stopOpt.get(), departures));
    }

    public record StopOverview(Stop stop, List<Departure> departures) {}

    public List<Stop> searchStopsByName(String name) {
    if (name == null || name.isBlank()) return List.of();
    String q = name.toLowerCase();
    return getAllStops().stream()
            .filter(s ->
                    (s.getName() != null && s.getName().toLowerCase().contains(q)) ||
                    (s.getId() != null && s.getId().toLowerCase().contains(q)) ||
                    (s.getLocation() != null && s.getLocation().toLowerCase().contains(q))
            )
            .toList();
}
    public List<Departure> getDeparturesForStop(String stopId) {
    return departureRepository.findByStopId(stopId);
}


}
