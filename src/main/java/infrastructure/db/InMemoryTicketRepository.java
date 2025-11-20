package infrastructure.db;

import core.domain.Ticket;
import core.port.out.TicketRepository;

import java.util.*;

public class InMemoryTicketRepository implements TicketRepository {

    private final Map<String, Ticket> store = new HashMap<>(); 
    // Simpelt in-memory lager for billetter

    @Override
    public void save(Ticket ticket) {
        store.put(ticket.getId(), ticket); 
        // Lagrer eller oppdaterer billett
    }

    @Override
    public Ticket findById(String id) {
        return store.get(id); 
        // Henter en billett etter ID
    }

    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(store.values()); 
        // Returnerer alle billetter som liste
    }

    @Override
    public void delete(String id) {
        store.remove(id); 
        // Sletter billett fra memory-store
    }
}