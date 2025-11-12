package core.domain;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/*

Representerer en lagret kombinasjon av reise og tilhørende kapasitet hentet fra sanntid.
 */
public record JourneySnapshot(
        String tripId,
        Journey journey,
        Optional<SeatAvailability> seatAvailability,
        LocalDateTime fetchedAt) {
    public JourneySnapshot {
        Objects.requireNonNull(tripId, "tripId");
        Objects.requireNonNull(journey, "journey");
        seatAvailability = seatAvailability == null ? Optional.empty() : seatAvailability;
        Objects.requireNonNull(fetchedAt, "fetchedAt");
    }
}
