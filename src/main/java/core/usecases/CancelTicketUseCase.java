package core.usecases;

import core.domain.Ticket;
import core.port.out.TicketRepository;

public class CancelTicketUseCase {

    private final TicketRepository ticketRepo;

    public CancelTicketUseCase(TicketRepository ticketRepo) {
        this.ticketRepo = ticketRepo;
    }

    public boolean cancel(String ticketId) {
        Ticket t = ticketRepo.findById(ticketId);

        if (t == null)
            return false;

        ticketRepo.delete(ticketId);

        return true;
    }
}
