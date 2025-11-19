package core.usecases;

import core.domain.Ticket;
import core.port.out.TicketRepository;

public class CancelTicketUseCase {

    private final TicketRepository ticketRepo; // Repo for billettlagring

    public CancelTicketUseCase(TicketRepository ticketRepo) {
        this.ticketRepo = ticketRepo;
    }

    public boolean cancel(String ticketId) {
        Ticket t = ticketRepo.findById(ticketId); // Sjekker om billetten finnes

        if (t == null)
            return false; // Kan ikke slette hvis den ikke finnes

        ticketRepo.delete(ticketId); // Sletter billett
        return true;
    }
}
