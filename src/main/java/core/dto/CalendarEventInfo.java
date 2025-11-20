package core.dto;

import java.time.LocalDateTime;

public record CalendarEventInfo (
    String id,              // Ekstern event-ID
    String summary,         // Tittel på kalender-event
    LocalDateTime startTime, // Starttid
    LocalDateTime endTime   // Sluttid
) {}
