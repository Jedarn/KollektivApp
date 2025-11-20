package app;

import infrastructure.db.MockStopRepository;
import core.usecases.StopSearchService;
import core.domain.Stop;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 Enhetstester for StopSearchService som ester prefikssøk, case-insensitivitet
 og håndtering av tomme søk.
 */

public class StopSearchServiceTest {
    private StopSearchService stopSearchService;

    @BeforeEach
    void setUp() {
        stopSearchService = new StopSearchService(new MockStopRepository());
    }

    @Test
    void shouldReturnStopsMatchingPrefix() {
        List<Stop> results = stopSearchService.searchStopsByName("Os");
        assertFalse(results.isEmpty());
        assertEquals("Oslo S", results.get(0).getName());
     }

     @Test
     void shouldBeCaseInsensitive() {
        List<Stop> results = stopSearchService.searchStopsByName("camp");
        assertEquals(1, results.size());
        assertEquals("Campus", results.get(0).getName());
     }

     @Test
     void shouldReturnEmptyListForEmptyQuery() {
        List<Stop> results = stopSearchService.searchStopsByName(" ");
        assertTrue(results.isEmpty());
     }
}
