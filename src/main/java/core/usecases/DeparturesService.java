package core.usecases;

import core.domain.Departure;
import core.port.DepartureRepository;
import core.port.StopRepository;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 Mye kluss mellom test og kontroller, men denne versjonen av departuresService gjør at både test og kontroller kan compile
 */
public class DeparturesService {

    private final DepartureRepository departureRepository; // may be null in tests
    private final StopRepository stopRepository;           // optional for stop validation

    public DeparturesService() {
        this(null, null);
    }

    public DeparturesService(DepartureRepository departureRepository,
                             StopRepository stopRepository) {
        this.departureRepository = departureRepository;
        this.stopRepository = stopRepository;
    }

    /**
     * Filtrerer og sortere departures fra en allerede gitt liste.
     */
    public List<Departure> getUpcomingDepartures(List<Departure> allDepartures, LocalDateTime now) {
        Objects.requireNonNull(allDepartures, "allDepartures");
        Objects.requireNonNull(now, "now");

        return allDepartures.stream()
                .filter(d -> !actualTime(d).isBefore(now))
                .sorted(Comparator.comparing(this::actualTime))
                .collect(Collectors.toList());
    }

    /**
     * Fetcher departures for et stop ved bruk av repository.
     * Krever at service ble konstruert med en DepartureRepository (used by Spring).
     *
     * @param stopId stop id
     * @param from   tidligst tid (LocalDateTime.now())
     * @param limit  maks rader (<=0 )
     */
    public List<Departure> getUpcomingDeparturesForStop(String stopId, LocalDateTime from, int limit) {
        Objects.requireNonNull(stopId, "stopId");
        Objects.requireNonNull(from, "from");

        if (departureRepository == null) {
            throw new IllegalStateException(
                    "DepartureRepository not configured. Use the port-based constructor " +
                            "or call getUpcomingDepartures(List, now) in tests.");
        }

        if (stopRepository != null) {
            stopRepository.findById(stopId).orElseThrow(
                    () -> new IllegalArgumentException("Unknown stopId: " + stopId)
            );
        }

        List<Departure> fetched = departureRepository.findUpcomingByStop(stopId, from, limit);
        return fetched.stream()
                .filter(d -> !actualTime(d).isBefore(from))
                .sorted(Comparator.comparing(this::actualTime))
                .collect(Collectors.toList());
    }

    /** Overload uten maksimal satt grense*/
    public List<Departure> getUpcomingDeparturesForStop(String stopId, LocalDateTime from) {
        return getUpcomingDeparturesForStop(stopId, from, 0);
    }

    /** Faktisk departure tid + delayMinutes. */
    private LocalDateTime actualTime(Departure d) {
        return d.getPlannedTime().plusMinutes(d.getDelayMinutes());
    }
}