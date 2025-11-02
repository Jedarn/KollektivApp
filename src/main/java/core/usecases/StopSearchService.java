package core.usecases;

import core.domain.Stop;
import core.port.StopRepository;


import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;


public class StopSearchService {

    private final StopRepository stopRepository;

    public StopSearchService(StopRepository stopRepository) {
        this.stopRepository = stopRepository;
    }
    

    /**
    * @param query søketekst, f.eks. "Sen" → returnerer "Sentrum".
    * @return Liste over stopp som matcher søketeksten.
    */

    public List<Stop> searchStopsByName(String query) {
        if (query == null || query.isBlank()) {
            return List.of();
        }

        String lowerQuery = query.trim().toLowerCase(Locale.ROOT);

        return stopRepository.findAll().stream()
                .filter(stop -> stop.getName() != null &&
                        stop.getName().toLowerCase(Locale.ROOT).startsWith(lowerQuery))
                .collect(Collectors.toList());
    }
}
