package core.port.out;

import core.domain.CalendarLink;
import core.dto.CalendarEventInfo;
import java.time.LocalDateTime;
import java.util.List;

public interface CalendarSyncPort {


    CalendarLink addEvent(
        String summary,
        String description,
        LocalDateTime start,
        LocalDateTime end
    );

    boolean deleteEvent(String externalId);

    List<CalendarEventInfo> listEvents();
    
}
