package no.gruppe13.kollektiv.domain;

public class Provider {

    private final String id;            // unik id
    private final String name;          // navn, f.eks. "Ruter"
    private final ProviderType type;    // type tilbyder
    private final boolean active;       // om den er aktiv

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