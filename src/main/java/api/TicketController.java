package api;

import java.util.List;

import core.domain.Ticket;
import core.usecases.BuyTicketUseCase;
import core.usecases.CancelTicketUseCase;
import core.port.out.TicketRepository;
import core.dto.TicketPurchaseRequest;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final BuyTicketUseCase buyUseCase;      // Use case for å kjøpe billett
    private final CancelTicketUseCase cancelUseCase; // Use case for å kansellere billett
    private final TicketRepository ticketRepo;       // Repo for å hente/lagre billetter

    public TicketController(
        BuyTicketUseCase buyUseCase,
        CancelTicketUseCase cancelUseCase,
        TicketRepository ticketRepo
    ){
        this.buyUseCase = buyUseCase;
        this.cancelUseCase = cancelUseCase;
        this.ticketRepo = ticketRepo;
    }

    @PostMapping("/buy")
    public Ticket buy(@RequestBody TicketPurchaseRequest req) {
        return buyUseCase.buyTicket(req.route, req.price, req.seatNumber);  
        // Kaller use case for billettkjøp
    }

    @DeleteMapping("/{ticketId}")
    public boolean cancel(@PathVariable String ticketId) {
        return cancelUseCase.cancel(ticketId);  
        // Kaller use case for avbestilling
    }

    @GetMapping
    public List<Ticket> list() {
        return ticketRepo.findAll();  
        // Returnerer alle billetter
    }

    @GetMapping("/{ticketId}")
    public Ticket get(@PathVariable String ticketId) {
        return ticketRepo.findById(ticketId);  
        // Henter en spesifikk billett
    }
}
