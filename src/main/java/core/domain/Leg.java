package core.domain;

import shared.Mode;

// en del av reisen med en transporttype.
public class Leg {
    private final Mode mode;
    private final String fromStop;
    private final String toStop;
    private final int durationMinutes;

    public Leg(Mode mode, String fromStop, String toStop, int durationMinutes) {
        this.mode = mode;
        this.fromStop = fromStop;
        this.toStop = toStop;
        this.durationMinutes = durationMinutes;
    }

    public Mode getMode() { return mode; }
    public String getFromStop() { return fromStop; }
    public String getToStop() { return toStop; }
    public int getDurationMinutes() { return durationMinutes; }
}