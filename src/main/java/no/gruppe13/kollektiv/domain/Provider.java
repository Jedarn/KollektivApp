package no.gruppe13.kollektiv.domain;

public class Provider {

    private String id;
    private String name;
    private ProviderType type;
    private String contactEmail;
    private String metadata;

    public Provider() {}

    public Provider(String id, String name, ProviderType type, String contactEmail, String metadata) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.contactEmail = contactEmail;
        this.metadata = metadata;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ProviderType getType() { return type; }
    public void setType(ProviderType type) { this.type = type; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }

    public String getMetadata() { return metadata; }
    public void setMetadata(String metadata) { this.metadata = metadata; }
}