package core.usecases;

import core.domain.CalendarLink;
import core.port.out.CalendarSyncPort;

import java.time.LocalDateTime;
import java.util.List;

import core.dto.CalendarEventInfo;

public class CreateCalendarEventUseCase {

    private final CalendarSyncPort calendarSyncPort;

    public CreateCalendarEventUseCase(CalendarSyncPort calendarSyncPort) {
        this.calendarSyncPort = calendarSyncPort;
    }

    public CalendarLink create(String summary,
                               String description,
                               LocalDateTime start,
                               LocalDateTime end) {

        return calendarSyncPort.addEvent(summary, description, start, end);
    }

    public boolean deleteEvent(String externalId) {
        return calendarSyncPort.deleteEvent(externalId);
    }

    public List<CalendarEventInfo> listEvents() {
        return calendarSyncPort.listEvents();
    }
}
