package core.dto;

public record SeatAvailabilityDto(
        String tripId,
        int capacity,
        int occupied,
        int available,

    // 0.0–1.0
        double loadFactor
) {}