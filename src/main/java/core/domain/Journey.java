package core.domain;
import java.util.List;

// En reise = liste av "legs".
public class Journey {
    private final List<Leg> legs;

    public Journey(List<Leg> legs, Departure departure, Stop fromStop, Stop toStop, int par, float par1) {
        this.legs = List.copyOf(legs);
    }

    public List<Leg> getLegs() {
        return legs;
    }
}
