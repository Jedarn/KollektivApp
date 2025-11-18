package api.dto;

import core.domain.Journey;
import core.dto.SeatAvailabilityDto;

import java.time.LocalDateTime;

/**
Representasjon av reisesnapshot med setekapasitet for API-respons.
 */
public record JourneySnapshotResponse(
        String tripId,
        Journey journey,
        SeatAvailabilityDto seatAvailability,
        LocalDateTime fetchedAt
) {}
