package core.usecases;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import core.domain.Journey;
import core.domain.Leg;
import core.domain.itinerary;
import shared.Mode;


public class itineraryService {

    
    public itinerary toItinerary(
            String id,
            String fromStopId,
            String toStopId,
            Journey journey,
            LocalDateTime departureTime,
            LocalDateTime arrivalTime,
            Integer totalPriceInCents
    ) {
        Objects.requireNonNull(journey, "journey");
        Objects.requireNonNull(departureTime, "departureTime");
        Objects.requireNonNull(arrivalTime, "arrivalTime");

        List<Leg> legs = journey.getLegs();

        List<Mode> primaryModes = extractPrimaryModes(legs);

        Duration totalDuration = Duration.between(departureTime, arrivalTime);

        return new itinerary(
                id,
                fromStopId,
                toStopId,
                departureTime,
                arrivalTime,
                totalDuration,
                legs,
                totalPriceInCents,
                primaryModes
        );
    }

    
     // liste over primary transporttyper i reisen.
    private List<Mode> extractPrimaryModes(List<Leg> legs) {
        List<Mode> out = new ArrayList<>();
        for (Leg l : legs) {
            Mode m = l.getMode();
            if (m == Mode.WALK) continue;          // walk telles ikke som primary
            if (!out.contains(m)) out.add(m);      // legger ikke til duplikater
        }
        return out;
    }
}
