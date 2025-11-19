package core.domain;

import java.util.List;
import java.util.Objects;

/**
 Representerer en potensiell reise mellom to stopp, bestående av ett eller flere delstrekninger.
 */
public class Journey {
    private final List<Leg> legs;
    private final Departure departure;
    private final Stop fromStop;
    private final Stop toStop;
    private final int totalDurationMinutes;
    private final float totalPriceInNok;

    public Journey(
            List<Leg> legs,
            Departure departure,
            Stop fromStop,
            Stop toStop,
            int totalDurationMinutes,
            float totalPriceInNok
    ) {
        this.legs = List.copyOf(Objects.requireNonNull(legs, "legs"));
        this.departure = departure;
        this.fromStop = Objects.requireNonNull(fromStop, "fromStop");
        this.toStop = Objects.requireNonNull(toStop, "toStop");
        this.totalDurationMinutes = totalDurationMinutes;
        this.totalPriceInNok = totalPriceInNok;
    }

    public List<Leg> getLegs() {
        return legs;
    }

    public Departure getDeparture() {
        return departure;
    }

    public Stop getFromStop() {
        return fromStop;
    }

    public Stop getToStop() {
        return toStop;
    }

    public int getTotalDurationMinutes() {
        return totalDurationMinutes;
    }

    public float getTotalPriceInNok() {
        return totalPriceInNok;
    }

    @Override
    public String toString() {
        return "Journey{" +
                "legs=" + legs.size() +
                ", from=" + fromStop.getName() +
                ", to=" + toStop.getName() +
                ", duration=" + totalDurationMinutes +
                "min, priceNok=" + totalPriceInNok +
                '}';
    }
}
