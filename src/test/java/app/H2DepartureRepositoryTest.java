package app;

import infrastructure.db.H2DatabaseInitializer;
import infrastructure.db.H2DepartureRepository;
import core.domain.Departure;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class H2DepartureRepositoryTest {


    @Test
    void loadsDepartureForExistingStop() {
        H2DatabaseInitializer.init();
        H2DepartureRepository repo = new H2DepartureRepository();

        List<Departure> departures = repo.findByStopId("STOP:OSLO-S");
        assertNotNull(departures, "Result should not be null");
        assertFalse(departures.isEmpty(), "Expected departures for stop_id = STOP:OSLO-S");

        

        Departure d = departures.get(0);

        assertNotNull(d.getTripId());
        assertNotNull(d.getLine());
        assertNotNull(d.getDestination());
        assertNotNull(d.getPlannedTime());

    }

    @Test
    void returnsEmptyListForUnknownStop() {
        H2DatabaseInitializer.init();

        H2DepartureRepository repo = new H2DepartureRepository();

        List<Departure> departures = repo.findByStopId("STOP:DOES-NOT-EXIST");

        assertNotNull(departures);
        assertTrue(departures.isEmpty(), "Expected empty list for unknown stop id");
    }
    
}
