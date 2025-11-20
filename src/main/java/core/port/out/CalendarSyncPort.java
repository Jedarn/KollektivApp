package core.port.out;

import core.domain.CalendarLink;
import core.dto.CalendarEventInfo;
import java.time.LocalDateTime;
import java.util.List;

public interface CalendarSyncPort {

    CalendarLink addEvent(
        String summary,        // Tittel på event
        String description,    // Beskrivelse
        LocalDateTime start,   // Starttid
        LocalDateTime end      // Sluttid
    ); // Oppretter event i ekstern kalender

    boolean deleteEvent(String externalId); 
    // Sletter event basert på ekstern Google-ID

    List<CalendarEventInfo> listEvents(); 
    // Henter alle events fra ekstern kalender
}
