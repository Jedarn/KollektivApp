package core.usecases;

import core.domain.Departure;
import core.domain.FilterSettings;
import core.domain.Journey;
import core.domain.Leg;
import core.domain.Stop;
import core.dto.JourneyRequest;
import shared.Mode;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JourneyService {
    public List<Journey> findJourneys(JourneyRequest request, FilterSettings filterSettings) {
        List<Journey> allJourneys = generateMockJourneys(request);
        return getFilteredJourneys(allJourneys, filterSettings);
    }

    public List<Journey> getFilteredJourneys(List<Journey> allJourneys, FilterSettings filterSettings) {
        return FilterService.filterJourneys(allJourneys, filterSettings);
    }

    private List<Journey> generateMockJourneys(JourneyRequest request) {
        List<Journey> journeys = new ArrayList<>();

        Stop fromStop = new Stop(request.getFromStopId(), "Sentralstasjonen", "Sentrum");
        Stop toStop = new Stop(request.getToStopId(), "Universitet", "Campus");

        LocalDateTime arrivalTime = request.getArrivalTime();
        LocalDateTime firstDepartureTime = arrivalTime.minusMinutes(40);

        List<Leg> busLegs = List.of(
                new Leg(Mode.BUS, fromStop.getName(), "Campus B", 20),
                new Leg(Mode.BUS, "Campus B", toStop.getName(), 10)
        );
        Departure busDeparture = new Departure(
                Mode.BUS,
                "31",
                toStop.getName(),
                firstDepartureTime,
                0
        );
        journeys.add(new Journey(busLegs, busDeparture, fromStop, toStop, 35, 38.0f));

        List<Leg> multimodalLegs = List.of(
                new Leg(Mode.BUS, fromStop.getName(), "Metro Station", 12),
                new Leg(Mode.WALK, "Metro Station", "Metro Station Entrance", 5),
                new Leg(Mode.METRO, "Metro Station Entrance", toStop.getName(), 15)
        );
        Departure metroDeparture = new Departure(
                Mode.METRO,
                "M2",
                toStop.getName(),
                firstDepartureTime.plusMinutes(5),
                0
        );
        journeys.add(new Journey(multimodalLegs, metroDeparture, fromStop, toStop, 45, 41.5f));

        return journeys;
    }
}
