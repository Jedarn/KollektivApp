package core.port.out;

import core.domain.Ticket;
import java.util.List;

public interface TicketRepository {

    void save(Ticket ticket);
    Ticket findById(String id);
    List<Ticket> findAll();
    void delete(String id);
}