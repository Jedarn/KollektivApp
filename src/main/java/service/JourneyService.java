// etter at man har søkt ruter:

package service;

import java.util.List;
import domain.Journey;
import domain.Departure;
import domain.Leg;
import domain.JourneyRequest;
import domain.Stop;
import filter.FilterService;
import filter.FilterSettings;
import shared.Mode;

import java.util.ArrayList;


public class JourneyService {
    public List<Journey> findJourneys(JourneyRequest request, FilterSettings filterSettings) {
        List<Journey> allJourneys = generateMockJourneys(request);
        JourneyService journeyService = new JourneyService();
        return journeyService.getFilteredJourneys(allJourneys, filterSettings);
    }

    public List<Journey> getFilteredJourneys(List<Journey> allJourneys, FilterSettings filterSettings) {
        return FilterService.filterJourneys(allJourneys, filterSettings);
    }

    private List<Journey> generateMockJourneys(JourneyRequest request) {
        List<Journey> journeys = new ArrayList<>();

        Stop fromStop = new Stop(request.getFromStopId(), "Sentralstasjonen", "Sentrum");
        Stop toStop = new Stop(request.getToStopId(), "Universitet", "Campus");
        
        Departure departure = new Departure(
            Mode.BUS, "31", "Universitet",
            request.getArrivalTime().minusMinutes(30), 0);

            List<Leg> legs = List.of(
                new Leg(Mode.BUS, request.getFromStopId(), request.getToStopId(), 25)
            );


            Journey journey = new Journey(legs, departure, fromStop, toStop, 25, 35.0f);
            journeys.add(journey);

        
        return journeys;
    }
}