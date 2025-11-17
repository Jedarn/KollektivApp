package app;

import core.domain.*;
import core.dto.JourneyRequest;
import core.port.out.JourneyRealtimePort;
import core.port.out.JourneyRepository;
import core.port.out.SeatAvailabilityPort;
import core.usecases.JourneyService;
import infrastructure.db.InMemoryJourneyRepository;
import org.junit.jupiter.api.Test;
import shared.Mode;

import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 Enhetstester for JourneyService, med fokus på caching av snapshots,
 setekapasitet og filtrering basert på FilterSettings.
 */

class JourneyServiceTest {

    private final JourneyRequest request = new JourneyRequest("STOP:A", "STOP:B",
            LocalDateTime.of(2025, 1, 1, 8, 0));

    @Test
    void storesSnapshotsWithSeatInformation() {
        JourneyRealtimePort realtimePort = req -> List.of(
                buildJourney("TRIP-A", Mode.BUS),
                buildJourney("TRIP-B", Mode.METRO));
        SeatAvailabilityPort seatPort = tripId -> Optional.of(new SeatAvailability(tripId, 50, 10));
        JourneyRepository repository = new InMemoryJourneyRepository();

        JourneyService service = new JourneyService(realtimePort, seatPort, repository);

        List<Journey> journeys = service.findJourneys(request, FilterSettings.allOn());
        assertEquals(2, journeys.size());

        List<JourneySnapshot> cached = service.getCachedSnapshots(request);
        assertEquals(2, cached.size());
        assertTrue(cached.stream().allMatch(snapshot -> snapshot.seatAvailability().isPresent()));
    }

    @Test
    void filtersSnapshotsUsingCachedData() {
        JourneyRealtimePort realtimePort = req -> List.of(
                buildJourney("TRIP-A", Mode.BUS),
                buildJourney("TRIP-B", Mode.METRO));
        SeatAvailabilityPort seatPort = tripId -> Optional.of(new SeatAvailability(tripId, 60, 30));
        JourneyRepository repository = new InMemoryJourneyRepository();

        JourneyService service = new JourneyService(realtimePort, seatPort, repository);
        service.refreshSnapshots(request);

        FilterSettings busOnly = FilterSettings.allOn().withAllowed(EnumSet.of(Mode.BUS));
        List<JourneySnapshot> filtered = service.getFilteredSnapshots(request, busOnly);

        assertEquals(1, filtered.size());
        assertEquals("TRIP-A", filtered.get(0).tripId());
    }

    private Journey buildJourney(String tripId, Mode mode) {
        Stop fromStop = new Stop("STOP:A", "From", "City");
        Stop toStop = new Stop("STOP:B", "To", "City");
        List<Leg> legs = List.of(new Leg(mode, fromStop.getName(), toStop.getName(), 15));
        Departure departure = new Departure(
                mode,
                tripId,
                "LINE-" + mode.name(),
                toStop.getName(),
                request.getArrivalTime().minusMinutes(30),
                0);
        return new Journey(legs, departure, fromStop, toStop, 20, 35.0f);
    }
}
