package core.domain;

import shared.Mode;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;


/**
 * Represents a real-time alert for public transport disruptions,
 * delays, or important service messages.
 */
public class Alert {

    private final String id;
    private final AlertCategory category;
    private final AlertSeverity severity;
    private final String message;
    private final LocalDateTime createdAt;

    private final List<Mode> modes;
    private final String line;
    private final String stopId;
    private final String region;

    
    public Alert(
            String id,
            AlertCategory category,
            AlertSeverity severity,
            String message,
            LocalDateTime createdAt
    ) {
        this(id, category, severity, message, createdAt, List.of(), null, null, null);
    }

    public Alert(
            String id,
            AlertCategory category,
            AlertSeverity severity,
            String message,
            LocalDateTime createdAt,
            List<Mode> modes,
            String line,
            String stopId,
            String region
    ) {
        this.id = Objects.requireNonNull(id, "id");
        this.category = Objects.requireNonNull(category, "category");
        this.message = Objects.requireNonNull(message, "message");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
        this.modes = (modes == null) ? List.of() : List.copyOf(modes);
        this.severity = severity;
        this.line = line;
        this.stopId = stopId;
        this.region = region;
    }

    //Melding
     public Alert(String id, String message) {
        this(
            id,
            AlertCategory.INFO,
            AlertSeverity.LOW,
            message,
            LocalDateTime.now(),
            List.of(),
            null,
            null,
            null
        );
    }


    // ===== Getters =====
    public String getId() {
        return id;
    }

    public AlertCategory getCategory() {
        return category;
    }

    public AlertSeverity getSeverity() {
        return severity;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<Mode> getModes() {
        return modes;
    }

    public String getLine() {
        return line;
    }

    public String getStopId() {
        return stopId;
    }

    public String getRegion() {
        return region;
    }

    @Override
    public String toString() {
        return String.format(
                "Alert{id='%s', category=%s, severity=%s, message='%s', line='%s', stopId='%s', region='%s'}",
                id, category, severity, message, line, stopId, region
        );
    }
}
