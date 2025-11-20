package app;

import core.domain.CalendarLink;
import core.dto.CalendarEventInfo;
import core.port.out.CalendarSyncPort;
import core.usecases.CreateCalendarEventUseCase;
import org.junit.jupiter.api.Test;
import api.CalendarController;
import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;


public class CalendarControllerTest {

    static class FakeCalendarPort implements CalendarSyncPort{
        Map<String, CalendarEventInfo> events = new HashMap<>();
        int id = 1;

        public CalendarLink addEvent(String summary, String desc, LocalDateTime start, LocalDateTime end) {
            String eid = "E" + (id++);
            events.put(eid, new CalendarEventInfo(eid, summary, start, end));
            return new CalendarLink(eid);
        }

        public boolean deleteEvent(String externalId) {
            return events.remove(externalId) != null;
        }

        public List<CalendarEventInfo> listEvents() {
            return new ArrayList<>(events.values());
        }
    }

    @Test
    void createListDeleteEvent() {
        FakeCalendarPort port = new FakeCalendarPort();
        CreateCalendarEventUseCase uc = new CreateCalendarEventUseCase(port);
        CalendarController controller = new CalendarController(uc);

        LocalDateTime now = LocalDateTime.now();

        CalendarController.CreateEventRequest req =
        new CalendarController.CreateEventRequest("Trip", "Test", now, now.plusHours(1));

        CalendarLink link = controller.createEvent(req);

        assertNotNull(link);
        assertEquals(1, controller.listEvents().size());

        assertTrue(controller.deleteEvent(link.getExternalId()));
        assertEquals(0, controller.listEvents().size());
    }
    
}
