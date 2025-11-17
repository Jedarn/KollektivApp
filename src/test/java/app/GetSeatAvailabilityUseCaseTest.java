package app;

import infrastructure.db.SeatAvailabilityMockAdapter;
import core.usecases.GetSeatAvailabilityUseCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GetSeatAvailabilityUseCaseTest {

    @Test
    void returnsAvailabilityForKnownTrip() {
        // Bruker mock-adapter med kjente testdata
        var adapter = new SeatAvailabilityMockAdapter();
        var uc = new GetSeatAvailabilityUseCase(adapter);
        // Henter kapasitet for en definert tripId
        var dto = uc.execute("TRIP-1001").orElseThrow();
        // Feltene skal henge sammen
        assertEquals("TRIP-1001", dto.tripId());
        assertTrue(dto.capacity() > 0);
        assertEquals(dto.capacity() - dto.occupied(), dto.available());
    }

    @Test
    void returnsEmptyForUnknownTrip() {
        // Ingen matchende tripId i mock-adapter
        var uc = new GetSeatAvailabilityUseCase(new SeatAvailabilityMockAdapter());
         // Ukjent trip skal gi tomt svar
        assertTrue(uc.execute("UNKNOWN").isEmpty());
    }
}