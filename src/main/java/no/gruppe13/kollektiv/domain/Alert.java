package no.gruppe13.kollektiv.domain;

import java.time.Instant;

public class Alert {

    private String id;
    private String providerId;
    private String userId;
    private AlertCategory category;
    private AlertSeverity severity;
    private String title;
    private String message;
    private Instant createdAt = Instant.now();
    private Instant readAt;

    public Alert() {}

    public Alert(String id, String providerId, String userId, AlertCategory category,
                 AlertSeverity severity, String title, String message) {
        this.id = id;
        this.providerId = providerId;
        this.userId = userId;
        this.category = category;
        this.severity = severity;
        this.title = title;
        this.message = message;
        this.createdAt = Instant.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProviderId() { return providerId; }
    public void setProviderId(String providerId) { this.providerId = providerId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public AlertCategory getCategory() { return category; }
    public void setCategory(AlertCategory category) { this.category = category; }

    public AlertSeverity getSeverity() { return severity; }
    public void setSeverity(AlertSeverity severity) { this.severity = severity; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getReadAt() { return readAt; }
    public void setReadAt(Instant readAt) { this.readAt = readAt; }
}