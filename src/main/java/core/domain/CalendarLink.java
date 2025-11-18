package core.domain;

public class CalendarLink {

    private final String externalId;

    public CalendarLink(String externalId) {
        this.externalId = externalId;
    }

    public String getExternalId() {
        return externalId;
    }

    @Override
    public String toString() {
        return "CalendarLink{" +
                "externalId='" + externalId + '\'' +
                '}';
    }
    
}
