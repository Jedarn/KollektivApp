package infrastructure.db;

import core.domain.JourneySnapshot;
import core.dto.JourneyRequest;
import core.port.out.JourneyRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;


/**
 Enkel in-memory implementasjon av JourneyRepository.
 Brukes som cache under utvikling og testing.
 */

public class InMemoryJourneyRepository implements JourneyRepository {

    private final Map<RequestKey, List<JourneySnapshot>> storage = new ConcurrentHashMap<>();

    @Override
    public void replaceSnapshots(JourneyRequest request, List<JourneySnapshot> snapshots) {
        Objects.requireNonNull(request, "request");
        Objects.requireNonNull(snapshots, "snapshots");
        storage.put(RequestKey.from(request), List.copyOf(snapshots));
    }

    @Override
    public List<JourneySnapshot> findSnapshots(JourneyRequest request) {
        Objects.requireNonNull(request, "request");
        return storage.getOrDefault(RequestKey.from(request), List.of());
    }

    private record RequestKey(String fromStopId, String toStopId, LocalDateTime arrivalTime) {
        static RequestKey from(JourneyRequest request) {
            return new RequestKey(
                    request.getFromStopId(),
                    request.getToStopId(),
                    request.getArrivalTime());
        }
    }
}
