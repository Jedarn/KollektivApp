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

    private final CreateCalendarEventUseCase useCase;

    public CalendarController(CreateCalendarEventUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping("/test")
    public String test() {
        return "Calendar API OK";
    }

    @PostMapping("/events")
    public CalendarLink createEvent(@RequestBody CreateEventRequest req) {
        return useCase.create(
                req.summary(),
                req.description(),
                req.start(),
                req.end()
        );
    }

    public record CreateEventRequest(
            String summary,
            String description,
            LocalDateTime start,
            LocalDateTime end
    ) {}

    @DeleteMapping("/events/{externalId}")
    public boolean deleteEvent(@PathVariable String externalId) {
        return useCase.deleteEvent(externalId.trim());
    }

    @GetMapping("/events")
    public List<CalendarEventInfo> listEvents() {
        return useCase.listEvents();
    }
}
