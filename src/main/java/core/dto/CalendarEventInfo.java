package core.dto;

import java.time.LocalDateTime;

public record CalendarEventInfo (
    String id,
    String summary,
    LocalDateTime startTime,
    LocalDateTime endTime
) {}
