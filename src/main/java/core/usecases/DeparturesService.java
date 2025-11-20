package core.usecases;

import core.domain.Departure;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


/**
 Use case-tjeneste som håndterer logikken for å hente kommende avganger.
 Brukes av API-laget for å vise sorterert liste over relevante avganger.
 */


public class DeparturesService {

    public List<Departure> getUpcomingDepartures(List<Departure> allDepartures, LocalDateTime now) {
        Objects.requireNonNull(allDepartures, "allDepartures");
        Objects.requireNonNull(now, "now");

        return allDepartures.stream()
                .filter(d -> !getActualTime(d).isBefore(now))
                .sorted(Comparator.comparing(this::getActualTime))
                .collect(Collectors.toList());
    }

    private LocalDateTime getActualTime(Departure d) {
        return d.getPlannedTime().plusMinutes(d.getDelayMinutes());
    }
}