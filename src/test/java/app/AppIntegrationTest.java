package app;

import api.AlertController;
import api.CalendarController;
import api.TicketController;

import app.providers.MockAlertProvider;

import core.domain.*;
import core.dto.TicketPurchaseRequest;
import core.dto.CalendarEventInfo;
import core.port.out.CalendarSyncPort;
import core.port.out.TicketRepository;
import core.port.out.SeatAvailabilityPort;
import core.port.out.JourneyRealtimePort;
import core.port.out.JourneyRepository;
import core.dto.JourneyRequest;

import core.usecases.*;

import infrastructure.db.*;

import org.junit.jupiter.api.Test;

import shared.Mode;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Oppdatert fullintegrasjonstest som dekker:
 * - H2 database (stops + departures)
 * - StopSearch
 * - DeparturesService
 * - Seat availability
 * - Journey real-time pipeline
 * - Ticket system (buy, get, cancel)
 * - Calendar events (via NoOp adapter om Google ikke finnes)
 * - Alerts (MockAlertProvider)
 */
public class AppIntegrationTest {

    @Test
    void fullSystemIntegration() {

        // -------------------------------------------------------------
        // 1) INIT H2 DATABASE
        // -------------------------------------------------------------
        H2DatabaseInitializer.init();

        H2StopRepository stopRepo = new H2StopRepository();
        H2DepartureRepository departureRepo = new H2DepartureRepository();

        List<Stop> allStops = stopRepo.findAll();
        assertFalse(allStops.isEmpty(), "Stops should be loaded from H2");

        // Search service
        StopSearchService stopSearch = new StopSearchService(stopRepo);
        List<Stop> osloS = stopSearch.searchStopsByName("oslo");
        assertFalse(osloS.isEmpty(), "Should find Oslo S");

        Stop osloStop = osloS.get(0);

        // -------------------------------------------------------------
        // 2) DEPARTURES
        // -------------------------------------------------------------
        List<Departure> departures = departureRepo.findByStopId(osloStop.getId());
        assertFalse(departures.isEmpty(), "OSLO-S should have departures");

        DeparturesService depService = new DeparturesService();
        LocalDateTime now = LocalDateTime.now();
        List<Departure> upcoming = depService.getUpcomingDepartures(departures, now);

        assertFalse(upcoming.isEmpty(), "There must be upcoming departures");

        // -------------------------------------------------------------
        // 3) SEAT AVAILABILITY
        // -------------------------------------------------------------
        SeatAvailabilityPort seatPort = tripId ->
                Optional.of(new SeatAvailability(tripId, 50, 10));

        GetSeatAvailabilityUseCase seatUseCase = new GetSeatAvailabilityUseCase(seatPort);

        var seatInfo = seatUseCase.execute(departures.get(0).getTripId());
        assertTrue(seatInfo.isPresent());

        // -------------------------------------------------------------
        // 4) JOURNEY SERVICE
        // -------------------------------------------------------------
        JourneyRealtimePort realtimePort = req -> List.of(
                demoJourney(osloStop)
        );

        JourneyRepository journeyRepo = new InMemoryJourneyRepository();
        JourneyService journeyService = new JourneyService(realtimePort, seatPort, journeyRepo);

        JourneyRequest jr = new JourneyRequest(
                osloStop.getId(),
                "STOP:CAMPUS",
                now.plusMinutes(20)
        );

        List<Journey> journeys = journeyService.findJourneys(jr, FilterSettings.allOn());
        assertFalse(journeys.isEmpty(), "Journeys should be returned");

        // -------------------------------------------------------------
        // 5) TICKET SYSTEM
        // -------------------------------------------------------------
        TicketRepository ticketRepo = new InMemoryTicketRepository();

        // NoOp calendar used if Google is missing
        CalendarSyncPort calendarPort = new CalendarSyncPort() {
            @Override
            public CalendarLink addEvent(String s, String d, LocalDateTime st, LocalDateTime e) {
                return new CalendarLink("CAL-TEST");
            }
            @Override
            public boolean deleteEvent(String id) { return true; }
            @Override
            public List<CalendarEventInfo> listEvents() { return List.of(); }
        };

        BuyTicketUseCase buyUC = new BuyTicketUseCase(ticketRepo, calendarPort);
        CancelTicketUseCase cancelUC = new CancelTicketUseCase(ticketRepo);

        TicketController ticketController = new TicketController(buyUC, cancelUC, ticketRepo);

        TicketPurchaseRequest req = new TicketPurchaseRequest();
        req.route = "Oslo S → Campus";
        req.price = 50.0f;
        req.seatNumber = 7;

        Ticket t = ticketController.buy(req);
        assertNotNull(t.getId());

        Ticket fetched = ticketController.get(t.getId());
        assertEquals(t.getId(), fetched.getId());

        assertEquals(1, ticketController.list().size());
        assertTrue(ticketController.cancel(t.getId()));
        assertEquals(0, ticketController.list().size());

        // -------------------------------------------------------------
        // 6) CALENDAR CONTROLLER
        // -------------------------------------------------------------
        CalendarController calendarController = new CalendarController(
                new CreateCalendarEventUseCase(calendarPort)
        );

        var created = calendarController.createEvent(
                new CalendarController.CreateEventRequest(
                        "Test event", "Demo", now, now.plusHours(1)
                )
        );

        assertEquals("CAL-TEST", created.getExternalId());

        // -------------------------------------------------------------
        // 7) ALERT SYSTEM
        // -------------------------------------------------------------
        MockAlertProvider mockAlerts = new MockAlertProvider();
        AlertController alertController = new AlertController(mockAlerts);

        List<Alert> alerts = alertController.getAlerts();
        assertFalse(alerts.isEmpty(), "Mock alerts should return at least one alert");

        // -------------------------------------------------------------
        // Done
        // -------------------------------------------------------------
        System.out.println("FULL INTEGRATION TEST PASSED ✔");
    }

    private Journey demoJourney(Stop from) {
        Stop to = new Stop("STOP:CAMPUS", "Campus", "University");

        List<Leg> legs = List.of(
                new Leg(Mode.BUS, from.getName(), "Nydalen", 10),
                new Leg(Mode.METRO, "Nydalen", "Campus", 10)
        );

        Departure dep = new Departure(
                Mode.BUS,
                "TRIP:TEST",
                "31",
                "Campus",
                LocalDateTime.now().plusMinutes(5),
                0
        );

        return new Journey(legs, dep, from, to, 20, 40.0f);
    }
}