package infrastructure.google;

import com.google.api.client.util.DateTime;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.EventDateTime;
import core.domain.CalendarLink;
import core.dto.CalendarEventInfo;
import core.port.out.CalendarSyncPort;


import java.io.IOException;
import java.time.LocalDateTime;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;


public class GoogleCalendarAdapter implements CalendarSyncPort {

    private final Calendar calendarService;

    public GoogleCalendarAdapter(Calendar calendarService) {
        this.calendarService = calendarService;
    }

    @Override
    public CalendarLink addEvent(
        String summary,
        String description,
        LocalDateTime start,
        LocalDateTime end
    ) {
        try {
            Event event = new Event()
                .setSummary(summary)
                .setDescription(description);

                DateTime startDate = toGoogleDateTime(start);
                DateTime endDate = toGoogleDateTime(end);


                EventDateTime startEvent = new EventDateTime()
                    .setDateTime(startDate)
                    .setTimeZone(ZoneId.systemDefault().toString());

                EventDateTime endEvent = new EventDateTime()
                    .setDateTime(endDate)
                    .setTimeZone(ZoneId.systemDefault().toString());

                event.setStart(startEvent);
                event.setEnd(endEvent);

                Event createdEvent = calendarService
                .events()
                .insert("primary", event)
                .execute();

                return new CalendarLink(createdEvent.getId());

        } catch (IOException e) {
            throw new RuntimeException("kunne ikke opprette kalenderhendelse", e);
        }
    }

    @Override
    public boolean deleteEvent(String externalId) {
        System.out.println("Deleting event with ID: " + externalId);
        try {
            Calendar.Events.Delete request = calendarService.events().delete("primary", externalId);
            request.execute();
            System.out.println("Event deleted successfully: " + externalId);
            return true;
        } catch (IOException e) {
            System.err.println("Error deleting event with ID " + externalId + ": " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<CalendarEventInfo> listEvents() {
        try {
            var events = calendarService.events()
            .list("primary")
            .setOrderBy("startTime")
            .setSingleEvents(true)
            .execute();

            List<CalendarEventInfo> list = new java.util.ArrayList<>();

            if (events.getItems() == null ) return list;

            for (var e : events.getItems()) {
                LocalDateTime start = null;
                LocalDateTime end = null;

                if (e.getStart() != null && e.getStart().getDateTime() != null) {
                    start = LocalDateTime.ofInstant(
                        Instant.ofEpochMilli(e.getStart().getDateTime().getValue()),
                        ZoneId.systemDefault()
                    );
                }

                if (e.getEnd() != null && e.getEnd().getDateTime() != null) {
                    end = LocalDateTime.ofInstant(
                        Instant.ofEpochMilli(e.getEnd().getDateTime().getValue()),
                        ZoneId.systemDefault()
                    );
                }

                list.add(new CalendarEventInfo(e.getId(), e.getSummary(), start, end));
            }
            return list;
        } catch (IOException ex) {
            System.err.println("Error listing calendar events: " + ex.getMessage());
            return List.of();
        }
    }

    private DateTime toGoogleDateTime(LocalDateTime ldt) {
        return new DateTime(
            java.util.Date
            .from(ldt.atZone(ZoneId.systemDefault()).toInstant())
        );
    }
    
}
