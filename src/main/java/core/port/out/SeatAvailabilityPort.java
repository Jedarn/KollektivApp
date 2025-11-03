package core.port.out;

import core.domain.SeatAvailability;

import java.util.Optional;

public interface SeatAvailabilityPort {
    /** hent setekapasitet for en gitt reise */
    Optional<SeatAvailability> findByTripId(String tripId);
}