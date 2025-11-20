package core.domain;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import shared.Mode;

// Itinerary = en planlagt reise A→B med tider, bein og pris.

public class itinerary {

    private final String id;

    private final String fromStopId;
    private final String toStopId;

    private final LocalDateTime departureTime;
    private final LocalDateTime arrivalTime;

    private final Duration totalDuration;

    private final List<Leg> legs;

    // totalpris estimat i øre/cent. Kan være null om ukjent.
    private final Integer totalPriceInCents;

    private final List<Mode> primaryModes;

    public itinerary(
            String id,
            String fromStopId,
            String toStopId,
            LocalDateTime departureTime,
            LocalDateTime arrivalTime,
            Duration totalDuration,
            List<Leg> legs,
            Integer totalPriceInCents,
            List<Mode> primaryModes
    ) {
        this.id = Objects.requireNonNull(id, "id");
        this.fromStopId = Objects.requireNonNull(fromStopId, "fromStopId");
        this.toStopId = Objects.requireNonNull(toStopId, "toStopId");
        this.departureTime = Objects.requireNonNull(departureTime, "departureTime");
        this.arrivalTime = Objects.requireNonNull(arrivalTime, "arrivalTime");
        this.totalDuration = Objects.requireNonNull(totalDuration, "totalDuration");
        this.legs = List.copyOf(legs);
        this.totalPriceInCents = totalPriceInCents;    // kan være null
        this.primaryModes = List.copyOf(primaryModes); 
    }

    public String getId() {
        return id;
    }

    public String getFromStopId() {
        return fromStopId;
    }

    public String getToStopId() {
        return toStopId;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public Duration getTotalDuration() {
        return totalDuration;
    }

    public List<Leg> getLegs() {
        return legs;
    }

    public Integer getTotalPriceInCents() {
        return totalPriceInCents;
    }

    public List<Mode> getPrimaryModes() {
        return primaryModes;
    }
}
