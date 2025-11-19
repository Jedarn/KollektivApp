package core.usecases;

import core.domain.CalendarLink;
import core.port.out.CalendarSyncPort;

import java.time.LocalDateTime;
import java.util.Objects;

public class CreateCalendarLinkUseCase {

    private final CalendarSyncPort calendarSyncPort; 
    // Port mot ekstern kalender

    public CreateCalendarLinkUseCase(CalendarSyncPort calendarSyncPort) {
        this.calendarSyncPort = Objects.requireNonNull(calendarSyncPort); 
        // Sikrer at port ikke er null
    }

    public CalendarLink execute(
        String summary,
        String description,
        LocalDateTime start,
        LocalDateTime end
    ) {
        // Validerer input
        Objects.requireNonNull(summary, "summary kan ikke være null");
        Objects.requireNonNull(description, "description kan ikke være null");
        Objects.requireNonNull(start, "start kan ikke være null");
        Objects.requireNonNull(end, "end kan ikke være null");

        return calendarSyncPort.addEvent(summary, description, start, end);
        // Oppretter kalender-event
    }

    public boolean deleteEvent(String externalId) {
        return calendarSyncPort.deleteEvent(externalId); 
        // Sletter event
    }
}

