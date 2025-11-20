package app.providers;

import core.domain.Departure;
import shared.Mode;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class MockDepartureProvider {

    public List<Departure> getDeparturesForStop(String stopId) {
        LocalDateTime now = LocalDateTime.now();
        return List.of(
                new Departure(Mode.BUS, tripId(stopId, "31"), "31", "Jernbanetorget", now.plusMinutes(5), 0),
                new Departure(Mode.TRAM, tripId(stopId, "12"), "12", "Majorstuen", now.plusMinutes(10), 1),
                new Departure(Mode.METRO, tripId(stopId, "M2"), "M2", "Sentrum", now.plusMinutes(15), 0)
        );
    }

    private String tripId(String stopId, String line) {
        return stopId + ":" + line;
    }
}
