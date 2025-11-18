package app.config;

/**
 Konfigurerer applikasjonens beans for bruk i Spring. Binder mock-adaptere og
 use cases sammen under kjøring.
 */

import core.port.StopRepository;
import api.CalendarController;
import core.port.DepartureRepository;
import core.port.out.JourneyRealtimePort;
import core.port.out.JourneyRepository;
import core.port.out.SeatAvailabilityPort;
import core.usecases.AlertService;
import core.usecases.DeparturesService;
import core.usecases.JourneyService;
import core.usecases.StopSearchService;
import core.usecases.StopService;
import infrastructure.db.InMemoryJourneyRepository;
import infrastructure.db.H2DepartureRepository;
import infrastructure.db.MockStopRepository;
import infrastructure.db.SeatAvailabilityMockAdapter;
import infrastructure.realtime.MockJourneyRealtimeAdapter;
import core.port.out.CalendarSyncPort;
import core.usecases.CancelTicketUseCase;
import core.usecases.BuyTicketUseCase;
import infrastructure.db.InMemoryTicketRepository;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import core.port.out.TicketRepository;

@Configuration
public class AppConfig {

    private final CalendarSyncPort calendarSyncPort;

    private final CalendarController calendarController;

    AppConfig(CalendarController calendarController, CalendarSyncPort calendarSyncPort) {
        this.calendarController = calendarController;
        this.calendarSyncPort = calendarSyncPort;
    }

    @Bean
    public StopRepository stopRepository() {
        return new MockStopRepository();
    }

    @Bean
    public DepartureRepository departureRepository() {
        return new H2DepartureRepository();
    }

    @Bean
    public StopService stopService(StopRepository stopRepository,
                                  DepartureRepository departureRepository) {
        return new StopService(stopRepository, departureRepository);
    }

    @Bean
    public StopSearchService stopSearchService(StopRepository stopRepository) {
        return new StopSearchService(stopRepository);
    }

    @Bean
    public DeparturesService departuresService() {
        return new DeparturesService();
    }

    @Bean
    public AlertService alertService() {
        return new AlertService();
    }

    @Bean
    public SeatAvailabilityPort seatAvailabilityPort() {
        return new SeatAvailabilityMockAdapter();
    }

    @Bean
    public JourneyRealtimePort journeyRealtimePort() {
        return new MockJourneyRealtimeAdapter();
    }

    @Bean
    public JourneyRepository journeyRepository() {
        return new InMemoryJourneyRepository();
    }

    @Bean
    public JourneyService journeyService(JourneyRealtimePort journeyRealtimePort,
                                         SeatAvailabilityPort seatAvailabilityPort,
                                         JourneyRepository journeyRepository) {
        return new JourneyService(journeyRealtimePort, seatAvailabilityPort, journeyRepository);
    }

    @Bean
    public TicketRepository ticketRepository() {
        return new InMemoryTicketRepository();
    }

  @Bean
public BuyTicketUseCase buyTicketUseCase() {
    return new BuyTicketUseCase(ticketRepository(), calendarSyncPort);
}

@Bean
public CancelTicketUseCase cancelTicketUseCase() {
    return new CancelTicketUseCase(ticketRepository());
}


}