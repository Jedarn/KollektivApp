package app.api;

import app.api.dto.JourneySnapshotResponse;
import core.domain.FilterSettings;
import core.domain.JourneySnapshot;
import core.domain.SeatAvailability;
import core.dto.JourneyRequest;
import core.dto.SeatAvailabilityDto;
import core.usecases.JourneyService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

/**
REST endepunkter for reisesøk og henting av snapshots med setekapasitet.
 */

@RestController
@RequestMapping("/api/journeys")
public class JourneyController {

    private final JourneyService journeyService;

    public JourneyController(JourneyService journeyService) {
        this.journeyService = journeyService;
    }

    @GetMapping
    public List<JourneySnapshotResponse> getJourneys(
            @RequestParam("from") String fromStopId,
            @RequestParam("to") String toStopId,
            @RequestParam("arrival")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime arrivalTime
    ) {
        JourneyRequest request = new JourneyRequest(fromStopId, toStopId, arrivalTime);
        List<JourneySnapshot> snapshots = journeyService.getFilteredSnapshots(request, FilterSettings.allOn());
        return snapshots.stream().map(this::toResponse).toList();
    }

    private JourneySnapshotResponse toResponse(JourneySnapshot snapshot) {
        return new JourneySnapshotResponse(
                snapshot.tripId(),
                snapshot.journey(),
                snapshot.seatAvailability().map(this::toDto).orElse(null),
                snapshot.fetchedAt()
        );
    }

    private SeatAvailabilityDto toDto(SeatAvailability seatAvailability) {
        return new SeatAvailabilityDto(
                seatAvailability.getTripId(),
                seatAvailability.getCapacity(),
                seatAvailability.getOccupied(),
                seatAvailability.getAvailable(),
                seatAvailability.getLoadFactor()
        );
    }
}
