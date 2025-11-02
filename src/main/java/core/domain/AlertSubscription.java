package core.domain;

import java.util.EnumSet;
import java.util.List;
import shared.Mode;

/**
 * Captures the user's alert preferences for modes, lines, and stops.
 */
public class AlertSubscription {
    private final EnumSet<Mode> modes;
    private final List<String> lines;
    private final List<String> stopIds;

    public AlertSubscription(EnumSet<Mode> modes, List<String> lines, List<String> stopIds) {
        this.modes = (modes == null || modes.isEmpty())
                ? EnumSet.noneOf(Mode.class)
                : EnumSet.copyOf(modes);
        this.lines = lines == null ? List.of() : List.copyOf(lines);
        this.stopIds = stopIds == null ? List.of() : List.copyOf(stopIds);
    }

    public EnumSet<Mode> getModes() {
        return EnumSet.copyOf(modes);
    }

    public List<String> getLines() {
        return lines;
    }

    public List<String> getStopIds() {
        return stopIds;
    }
}
