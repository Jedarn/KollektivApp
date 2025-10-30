package infrastructure.db;

import core.domain.SeatAvailability;
import core.port.out.SeatAvailabilityPort;

import java.time.LocalTime;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Mocke “sanntid”, genererer/lagrer noen verdier i minne.
 * Kan byttes ut med ekte klient senere uten å røre use-cases.
 */
public class SeatAvailabilityMockAdapter implements SeatAvailabilityPort {

    private final Map<String, SeatAvailability> store = new ConcurrentHashMap<>();

    public SeatAvailabilityMockAdapter() {
        // Noen faste trips + en med “varierende” antall opptatte seter
        store.put("TRIP-1001", new SeatAvailability("TRIP-1001", 60, 12));
        store.put("TRIP-1002", new SeatAvailability("TRIP-1002", 40, 33));
        store.put("TRIP-1003", new SeatAvailability("TRIP-1003", 80, LocalTime.now().getSecond() % 80));
    }

    @Override
    public Optional<SeatAvailability> findByTripId(String tripId) {
        return Optional.ofNullable(store.get(tripId));
    }

    // For testing, kan brukes til å oppdatere mock-data
    public void upsert(String tripId, int capacity, int occupied) {
        store.put(tripId, new SeatAvailability(tripId, capacity, occupied));
    }
}