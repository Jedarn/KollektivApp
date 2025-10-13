package domain;

import java.util.List;

// En reise = liste av "legs".
public class Journey {
    private final List<Leg> legs;
    private final Departure firstDeparture;
    private final Stop fromStop;
    private final Stop toStop;
    private final int totalMinutes;
    private final float estimatedPrice;

    public Journey(List<Leg> legs, Departure firstDeparture, Stop fromStop, Stop toStop, int totalMinutes, float estimatedPrice) {
        this.legs = List.copyOf(legs);
        this.firstDeparture = firstDeparture;
        this.fromStop = fromStop;  
        this.toStop = toStop;
        this.totalMinutes = totalMinutes;
        this.estimatedPrice = estimatedPrice;
    }

    public List<Leg> getLegs() {
        return legs;
    }

    public Departure getFirstDeparture() {
        return firstDeparture;
    }

    public Stop getFromStop() {
        return fromStop;
    }

    public Stop getToStop() {
        return toStop;
    }

    public int getTotalMinutes() {
        return totalMinutes;
    }

    public float getEstimatedPrice() {
        return estimatedPrice;
    }
}
