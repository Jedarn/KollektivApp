package core.usecases;

import core.domain.CalendarLink;
import core.port.out.CalendarSyncPort;

import java.time.LocalDateTime;
import java.util.List;

import core.dto.CalendarEventInfo;

public class CreateCalendarEventUseCase {

    private final CalendarSyncPort calendarSyncPort; 
    // Port som snakker med ekstern kalender (Google)

    public CreateCalendarEventUseCase(CalendarSyncPort calendarSyncPort) {
        this.calendarSyncPort = calendarSyncPort;
    }

    public CalendarLink create(String summary,
                               String description,
                               LocalDateTime start,
                               LocalDateTime end) {

        return calendarSyncPort.addEvent(summary, description, start, end);
        // Oppretter event via ekstern kalender
    }

    public boolean deleteEvent(String externalId) {
        return calendarSyncPort.deleteEvent(externalId); 
        // Sletter event
    }

    public List<CalendarEventInfo> listEvents() {
        return calendarSyncPort.listEvents(); 
        // Henter alle kalender-events
    }
}
