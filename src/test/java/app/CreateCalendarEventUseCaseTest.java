package app;

import core.domain.CalendarLink;
import core.dto.CalendarEventInfo;
import core.port.out.CalendarSyncPort;
import core.usecases.CreateCalendarEventUseCase;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class CreateCalendarEventUseCaseTest {

    @Test
    void delegatesToSyncPort() {
    CalendarSyncPort port = new CalendarSyncPort() {
        public CalendarLink addEvent(String s, String d, LocalDateTime a, LocalDateTime b) {
            return new CalendarLink("X1");
        }
        public boolean deleteEvent(String id) {
            return true;
        }
        public List<CalendarEventInfo> listEvents(){
            return List.of();
        }
    };
    

    var uc = new CreateCalendarEventUseCase(port);
    var start = LocalDateTime.now().plusHours(1);
    var link = uc.create("title","desc", start, start.plusHours(1));

    assertEquals("X1", link.getExternalId());
    
}
}
