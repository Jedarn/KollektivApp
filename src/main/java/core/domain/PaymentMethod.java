package core.domain;

/**
 Betalingsmetode med visningsnavn og aktiv status.
 */

public class PaymentMethod {

    private final String id;
    private final String displayName;
    private final boolean active;

    public PaymentMethod(String id, String displayName, boolean active) {
        this.id = id;
        this.displayName = displayName;
        this.active = active;
    }
    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public boolean isActive() { return active; }
}