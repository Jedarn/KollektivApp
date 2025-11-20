package core.domain;

public class CalendarLink {

    private final String externalId; // ID til kalender-event i ekstern kalender (Google)

    public CalendarLink(String externalId) {
        this.externalId = externalId; // Setter ekstern ID
    }

    public String getExternalId() {
        return externalId; // Returnerer ID
    }

    @Override
    public String toString() {
        return "CalendarLink{" +
                "externalId='" + externalId + '\'' +
                '}'; // Enkel tekstrepresentasjon
    }
}

