package core.usecases;

import core.domain.FilterSettings;
import core.domain.Journey;
import core.domain.JourneySnapshot;
import core.domain.SeatAvailability;
import core.dto.JourneyRequest;
import core.port.out.JourneyRealtimePort;
import core.port.out.JourneyRepository;
import core.port.out.SeatAvailabilityPort;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 Tjeneste for henting og filtrering av reiser.
 */

public class JourneyService {

    private final JourneyRealtimePort realtimePort;
    private final SeatAvailabilityPort seatAvailabilityPort;
    private final JourneyRepository journeyRepository;

    public JourneyService(JourneyRealtimePort realtimePort,
            SeatAvailabilityPort seatAvailabilityPort,
            JourneyRepository journeyRepository) {
        this.realtimePort = Objects.requireNonNull(realtimePort, "realtimePort");
        this.seatAvailabilityPort = Objects.requireNonNull(seatAvailabilityPort, "seatAvailabilityPort");
        this.journeyRepository = Objects.requireNonNull(journeyRepository, "journeyRepository");
    }

    public List<Journey> findJourneys(JourneyRequest request, FilterSettings filterSettings) {
        Objects.requireNonNull(request, "request");
        Objects.requireNonNull(filterSettings, "filterSettings");
        List<JourneySnapshot> snapshots = refreshSnapshots(request);
        List<Journey> allJourneys = snapshots.stream()
                .map(JourneySnapshot::journey)
                .toList();
        return getFilteredJourneys(allJourneys, filterSettings);
    }

    public List<JourneySnapshot> refreshSnapshots(JourneyRequest request) {
        Objects.requireNonNull(request, "request");
        List<Journey> realtimeJourneys = realtimePort.fetchJourneys(request);
        List<JourneySnapshot> snapshots = realtimeJourneys.stream()
                .map(this::createSnapshot)
                .toList();
        journeyRepository.replaceSnapshots(request, snapshots);
        return snapshots;
    }

    public List<JourneySnapshot> getCachedSnapshots(JourneyRequest request) {
        Objects.requireNonNull(request, "request");
        return journeyRepository.findSnapshots(request);
    }

    public List<JourneySnapshot> getFilteredSnapshots(JourneyRequest request, FilterSettings filterSettings) {
        Objects.requireNonNull(request, "request");
        Objects.requireNonNull(filterSettings, "filterSettings");
        List<JourneySnapshot> snapshots = getCachedSnapshots(request);
        if (snapshots.isEmpty()) {
            snapshots = refreshSnapshots(request);
        }
        var allowedTripIds = FilterService.filterJourneys(
                snapshots.stream().map(JourneySnapshot::journey).toList(),
                filterSettings)
                .stream()
                .map(j -> j.getDeparture() != null ? j.getDeparture().getTripId() : null)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        return snapshots.stream()
                .filter(snapshot -> allowedTripIds.contains(snapshot.tripId()))
                .toList();
    }

    public List<Journey> getFilteredJourneys(List<Journey> allJourneys, FilterSettings filterSettings) {
        Objects.requireNonNull(allJourneys, "allJourneys");
        Objects.requireNonNull(filterSettings, "filterSettings");
        return FilterService.filterJourneys(allJourneys, filterSettings);
    }

    private JourneySnapshot createSnapshot(Journey journey) {
        var departure = journey.getDeparture();
        String tripId = departure != null ? departure.getTripId() : "journey-" + journey.hashCode();
        Optional<SeatAvailability> seatAvailability = departure == null
                ? Optional.empty()
                : seatAvailabilityPort.findByTripId(tripId);

        return new JourneySnapshot(
                tripId,
                journey,
                seatAvailability,
                LocalDateTime.now());
    }
}
