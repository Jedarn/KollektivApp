package core.usecases;

import core.domain.Departure;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * DeparturesService
 *
 * Brukes av:
 *  - DepartureController (API) for å vise kommende avganger på et stopp (F1, F8)
 *  - AppIntegrationTest for å teste sortering og filtrering.
 *
 * Tar inn en liste med avganger (som allerede kan være knyttet til ett stopp),
 * filtrerer bort avganger som har gått, og sorterer stigende på faktisk
 * avgangstid (planlagt tid + forsinkelse).
 */
public class DeparturesService {

    // Tom konstruktør – nødvendig siden DepartureController gjør new DeparturesService()
    public DeparturesService() {
    }

    /**
     * Filtrer og sorter kommende avganger.
     *
     * @param allDepartures alle relevante avganger (f.eks. for ett stopp)
     * @param now           "nå"-tidspunktet (f.eks. LocalDateTime.now())
     * @return liste med kommende avganger, sortert på faktisk avgangstid
     */
    public List<Departure> getUpcomingDepartures(List<Departure> allDepartures, LocalDateTime now) {
        Objects.requireNonNull(allDepartures, "allDepartures");
        Objects.requireNonNull(now, "now");

        return allDepartures.stream()
                // ta bare avganger som ikke har gått ennå
                .filter(d -> !getActualTime(d).isBefore(now))
                // sorter på faktisk avgangstid
                .sorted(Comparator.comparing(this::getActualTime))
                .collect(Collectors.toList());
    }

    /**
     * Faktisk avgangstid = planlagt tid + forsinkelse.
     * Hvis noe er null, dyttes den helt til "slutten" ved å bruke LocalDateTime.MAX.
     */
    private LocalDateTime getActualTime(Departure d) {
        if (d == null || d.getPlannedTime() == null) {
            return LocalDateTime.MAX;
        }
        return d.getPlannedTime().plusMinutes(d.getDelayMinutes());
    }
}