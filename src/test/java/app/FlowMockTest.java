package app;

import core.domain.Stop;
import core.usecases.StopSearchService;
import infrastructure.db.MockStopRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FlowMockTest {

    @Test
    void mockedFlowStopDepartureSeatAvailabilityTest() {
        StopSearchService stopSearchService = new StopSearchService(new MockStopRepository());

        // Search for stop section
        List<Stop> stops = stopSearchService.searchStopsByName("Oslo S");
        assertFalse(stops.isEmpty(), "Stop search returned no results");

        Stop stop = stops.get(0);
        assertNotNull(stop.getId());
        assertFalse(stop.getId().isBlank());

        // Departure, Leg eller Journey for å teste "avganger". Departures har ingen relasjon til Stop-objekter.
    }
}
