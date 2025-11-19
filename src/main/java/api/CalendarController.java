package api;

import core.domain.CalendarLink;
import core.usecases.CreateCalendarEventUseCase;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

import core.dto.CalendarEventInfo;

@RestController
@RequestMapping("/api/calendar")
public class CalendarController {

    private final CreateCalendarEventUseCase useCase; // Use case for kalender-hendelser

    public CalendarController(CreateCalendarEventUseCase useCase) {
        this.useCase = useCase; // Injiserer use case
    }

    @GetMapping("/test")
    public String test() {
        return "Calendar API OK"; // Enkel test-endpoint
    }

    @PostMapping("/events")
    public CalendarLink createEvent(@RequestBody CreateEventRequest req) {
        return useCase.create(
                req.summary(),
                req.description(),
                req.start(),
                req.end()
        ); // Oppretter kalender-event i Google Calendar
    }

    public record CreateEventRequest(
            String summary,       // Event-tittel
            String description,   // Event-beskrivelse
            LocalDateTime start,  // Starttid
            LocalDateTime end     // Sluttid
    ) {}

    @DeleteMapping("/events/{externalId}")
    public boolean deleteEvent(@PathVariable String externalId) {
        return useCase.deleteEvent(externalId.trim()); 
        // Sletter event via ekstern kalender-ID
    }

    @GetMapping("/events")
    public List<CalendarEventInfo> listEvents() {
        return useCase.listEvents(); 
        // Henter liste over alle kalender-events
    }
}

