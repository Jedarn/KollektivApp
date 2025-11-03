package app;

import infrastructure.db.SeatAvailabilityMockAdapter;
import core.usecases.GetSeatAvailabilityUseCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GetSeatAvailabilityUseCaseTest {

    @Test
    void returnsAvailabilityForKnownTrip() {
        var adapter = new SeatAvailabilityMockAdapter();
        var uc = new GetSeatAvailabilityUseCase(adapter);

        var dto = uc.execute("TRIP-1001").orElseThrow();
        assertEquals("TRIP-1001", dto.tripId());
        assertTrue(dto.capacity() > 0);
        assertEquals(dto.capacity() - dto.occupied(), dto.available());
    }

    @Test
    void returnsEmptyForUnknownTrip() {
        var uc = new GetSeatAvailabilityUseCase(new SeatAvailabilityMockAdapter());
        assertTrue(uc.execute("UNKNOWN").isEmpty());
    }
}