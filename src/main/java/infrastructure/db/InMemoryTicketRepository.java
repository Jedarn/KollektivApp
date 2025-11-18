package infrastructure.db;

import core.domain.Ticket;
import core.port.out.TicketRepository;

import java.util.*;

public class InMemoryTicketRepository implements TicketRepository {

    private final Map<String, Ticket> store = new HashMap<>();

    @Override
    public void save(Ticket ticket) {
        store.put(ticket.getId(), ticket);
    }

    @Override
    public Ticket findById(String id) {
        return store.get(id);
    }

    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(String id) {
        store.remove(id);
    }
}
