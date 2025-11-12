package app;

import core.domain.Departure;
import core.usecases.DeparturesService;
import shared.Mode;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class DeparturesServiceTest {

    private final DeparturesService service = new DeparturesService();

    @Test
    void returnsOnlyUpcomingDeparturesSortedByTime() {
        LocalDateTime now = LocalDateTime.of(2025, 10, 31, 12, 0);

        // test av randome avreiser:
        Departure d1 = new Departure(Mode.BUS, "TRIP-31-A", "31", "Sentrum",
                now.minusMinutes(10), 0); // past
        Departure d2 = new Departure(Mode.BUS, "TRIP-31-B", "31", "Grorud",
                now.plusMinutes(15), 0); // future
        Departure d3 = new Departure(Mode.TRAM, "TRIP-19-A", "19", "Majorstuen",
                now.plusMinutes(5), 2);  // slightly delayed
        Departure d4 = new Departure(Mode.METRO, "TRIP-4-A", "4", "Storo",
                now.plusMinutes(20), 0); // future

        List<Departure> all = List.of(d1, d2, d3, d4);

        var result = service.getUpcomingDepartures(all, now);

        // assertions
        assertEquals(3, result.size(), "Kun fremtidige avganger skal inkluderes");

        assertEquals("19", result.get(0).getLine(), "Avgangene skal sorteres etter faktisk tid");
        assertEquals("31", result.get(1).getLine());
        assertEquals("4", result.get(2).getLine());
    }

    @Test
    void handlesEmptyListGracefully() {
        var result = service.getUpcomingDepartures(List.of(), LocalDateTime.now());
        assertTrue(result.isEmpty());
    }

    @Test
    void handlesNullArguments() {
        assertThrows(NullPointerException.class, () ->
                service.getUpcomingDepartures(null, LocalDateTime.now()));
        assertThrows(NullPointerException.class, () ->
                service.getUpcomingDepartures(List.of(), null));
    }
}
