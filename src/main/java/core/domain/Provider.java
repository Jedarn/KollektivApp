package core.domain;
public class Provider {

/**
 Representerer en kollektiv aktør med type, navn og aktiv status.
 */

    private final String id;
    private final String name;
    private final ProviderType type;
    private final boolean active;

    public Provider(String id, String name, ProviderType type, boolean active) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.active = active;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public ProviderType getType() { return type; }
    public boolean isActive() { return active; }
}