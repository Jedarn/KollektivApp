package no.gruppe13.kollektiv.domain;

import java.time.LocalDateTime;

public class Alert {

    private final String id;
    private final AlertCategory category;
    private final AlertSeverity severity;
    private final String message;
    private final LocalDateTime createdAt;

    public Alert(String id,
                 AlertCategory category,
                 AlertSeverity severity,
                 String message,
                 LocalDateTime createdAt) {
        this.id = id;
        this.category = category;
        this.severity = severity;
        this.message = message;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public AlertCategory getCategory() { return category; }
    public AlertSeverity getSeverity() { return severity; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}