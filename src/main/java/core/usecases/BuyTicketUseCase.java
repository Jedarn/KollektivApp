package core.usecases;

import core.domain.Ticket;
import core.domain.CalendarLink;
import core.port.out.CalendarSyncPort;
import core.port.out.TicketRepository;

import java.time.LocalDateTime;

public class BuyTicketUseCase {

    private final TicketRepository ticketRepository;
    private final CalendarSyncPort calendarPort;

    public BuyTicketUseCase(TicketRepository ticketRepository, CalendarSyncPort calendarPort) {
        this.ticketRepository = ticketRepository;
        this.calendarPort = calendarPort;
    }

    public Ticket buyTicket(String route, float price, int seatNumber) {

        // 1. Lag billett
        Ticket ticket = new Ticket(price, route, seatNumber);

        // 2. Opprett Google Calendar-event (dummy tidspunkt)
        LocalDateTime start = LocalDateTime.now().plusHours(1);
        LocalDateTime end = start.plusMinutes(30);

        CalendarLink link = calendarPort.addEvent(
            "Reise " + route,
            "Billett kjøpt",
            start,
            end
        );

        // 3. Lagre event-ID i billetten
        ticket.setCalendarEventId(link.getExternalId());

        // 4. Lagre billett i repository
        ticketRepository.save(ticket);

        return ticket;
    }
}

