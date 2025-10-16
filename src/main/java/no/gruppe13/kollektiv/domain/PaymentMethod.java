package no.gruppe13.kollektiv.domain;

public class PaymentMethod {

    private String id;
    private String displayName;
    private boolean active = true;

    public PaymentMethod() {}

    public PaymentMethod(String id, String displayName, boolean active) {
        this.id = id;
        this.displayName = displayName;
        this.active = active;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}