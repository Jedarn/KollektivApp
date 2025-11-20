package app;

import core.domain.Ticket;
import core.dto.TicketPurchaseRequest;
import core.port.out.CalendarSyncPort;
import core.usecases.BuyTicketUseCase;
import core.usecases.CancelTicketUseCase;
import infrastructure.db.InMemoryTicketRepository;
import core.domain.CalendarLink;
import core.dto.CalendarEventInfo;

import org.junit.jupiter.api.Test;

import api.TicketController;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TicketControllerTest {

       static class FakeCalendarPort implements CalendarSyncPort {

        @Override
        public CalendarLink addEvent(String summary, String description, LocalDateTime start, LocalDateTime end) {
            return new CalendarLink("CAL-1");
        }

        @Override
        public boolean deleteEvent(String externalId) {
            return true;
        }

        @Override
        public List<CalendarEventInfo> listEvents() {
            return List.of();
        }
    }

    @Test
    void buyListGetAndCancelTicket() {
        InMemoryTicketRepository repo = new InMemoryTicketRepository();
        FakeCalendarPort calendar = new FakeCalendarPort();

        BuyTicketUseCase buy = new BuyTicketUseCase(repo, calendar);
        CancelTicketUseCase cancel = new CancelTicketUseCase(repo);

        TicketController controller = new TicketController(buy, cancel, repo);

        TicketPurchaseRequest req = new TicketPurchaseRequest();
        req.route = "Oslo→Campus";  // MUST match assertion
        req.price = 50.0f;
        req.seatNumber = 3;

        Ticket t = controller.buy(req);

        assertNotNull(t.getId());
        assertEquals("Oslo→Campus", t.getRoute());
        assertEquals(1, controller.list().size());

        Ticket fetched = controller.get(t.getId());
        assertEquals(t.getId(), fetched.getId());

        assertTrue(controller.cancel(t.getId()));
        assertEquals(0, controller.list().size());
    }
    }
    

