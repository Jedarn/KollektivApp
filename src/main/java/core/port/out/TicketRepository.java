package core.port.out;

import core.domain.Ticket;
import java.util.List;

public interface TicketRepository {

    void save(Ticket ticket);       // Lagre eller oppdatere billett
    Ticket findById(String id);     // Hente billett etter ID
    List<Ticket> findAll();         // Hente alle billetter
    void delete(String id);         // Slette billett
}
