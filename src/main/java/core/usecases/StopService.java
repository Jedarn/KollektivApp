package core.usecases;


import core.domain.Departure;
import core.domain.Stop;
import core.port.StopRepository;

import java.util.List;
import java.util.Optional;

/**
 Tjeneste for oppslag av stopp og enkel oversiktsinformasjon.
 */

public class StopService {
    
    private final StopRepository stopRepository;

    public StopService(StopRepository stopRepository) {
        this.stopRepository = stopRepository;
    }

    public Optional<Stop> getStop(String stopId) {
        return stopRepository.findById(stopId);
    }

    public List<Stop> getAllStops() {
        return stopRepository.findAll();
    }



    public Optional<StopOverview> getStopOverview(String StopId){
        Optional<Stop> stopOpt = stopRepository.findById(StopId);
        if (stopOpt.isEmpty()) {
            return Optional.empty();
        }
        Stop stop = stopOpt.get();
        List<Departure> departures = List.of();
        return Optional.of(new StopOverview(stop, departures));
    }

    public record  StopOverview(Stop stop, List<Departure> departures){}

}
