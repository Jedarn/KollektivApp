package app.api.dto;

/**
Responsmodell for et reisesnapshot, inkludert setekapasitet og tidspunkt hentet.
 */

import core.domain.Journey;
import core.dto.SeatAvailabilityDto;

import java.time.LocalDateTime;

public record JourneySnapshotResponse(
        String tripId,
        Journey journey,
        SeatAvailabilityDto seatAvailability,
        LocalDateTime fetchedAt
) {}
