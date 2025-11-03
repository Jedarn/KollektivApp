package core.usecases;

import core.domain.SeatAvailability;
import core.port.out.SeatAvailabilityPort;
import core.dto.SeatAvailabilityDto;

import java.util.Optional;

public class GetSeatAvailabilityUseCase {

    private final SeatAvailabilityPort seatPort;

    public GetSeatAvailabilityUseCase(SeatAvailabilityPort seatPort) {
        this.seatPort = seatPort;
    }

    /**
     * Henter DTO som kan mappes direkte inn i Departure-/Journey-visning.
     * Returnerer empty hvis vi ikke har data (unngår å knekke eksisterende visninger)
     */
    public Optional<SeatAvailabilityDto> execute(String tripId) {
        return seatPort.findByTripId(tripId).map(this::toDto);
    }

    private SeatAvailabilityDto toDto(SeatAvailability s) {
        return new SeatAvailabilityDto(
                s.getTripId(),
                s.getCapacity(),
                s.getOccupied(),
                s.getAvailable(),
                s.getLoadFactor()
        );
    }
}