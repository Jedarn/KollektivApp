package app;

/**
 Enhetstest for JourneyController som sjekker at sanntidsdata, snapshots og
 setekapasitet blir koblet riktig sammen gjennom use case-laget.
 */

import app.api.JourneyController;
import app.api.dto.JourneySnapshotResponse;
import core.domain.Departure;
import core.domain.Journey;
import core.domain.Leg;
import core.domain.Stop;
import core.dto.JourneyRequest;
import core.domain.SeatAvailability;
import core.port.out.JourneyRealtimePort;
import core.port.out.JourneyRepository;
import core.port.out.SeatAvailabilityPort;
import core.usecases.JourneyService;
import infrastructure.db.InMemoryJourneyRepository;
import org.junit.jupiter.api.Test;
import shared.Mode;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class JourneyControllerTest {

    @Test
    void returnsSnapshotsWithSeatData() {
        JourneyRealtimePort realtimePort = request -> List.of(createJourney(request));
        SeatAvailabilityPort seatPort = tripId -> Optional.of(new SeatAvailability(tripId, 50, 5));
        JourneyRepository repository = new InMemoryJourneyRepository();
        JourneyService journeyService = new JourneyService(realtimePort, seatPort, repository);
        JourneyController controller = new JourneyController(journeyService);

        LocalDateTime arrival = LocalDateTime.of(2025, 1, 1, 9, 0);
        List<JourneySnapshotResponse> responses = controller.getJourneys("STOP:A", "STOP:B", arrival);

        assertEquals(1, responses.size());
        JourneySnapshotResponse response = responses.getFirst();
        assertEquals("TRIP-TEST", response.tripId());
        assertNotNull(response.seatAvailability());
        assertEquals(45, response.journey().getTotalDurationMinutes());
    }

    private Journey createJourney(JourneyRequest request) {
        Stop from = new Stop(request.getFromStopId(), "From", "City");
        Stop to = new Stop(request.getToStopId(), "To", "City");
        List<Leg> legs = List.of(
                new Leg(Mode.BUS, "From", "Mid", 15),
                new Leg(Mode.METRO, "Mid", "To", 30));
        Departure departure = new Departure(
                Mode.BUS,
                "TRIP-TEST",
                "31",
                to.getName(),
                request.getArrivalTime().minusMinutes(45),
                0);
        return new Journey(legs, departure, from, to, 45, 40.0f);
    }
}
