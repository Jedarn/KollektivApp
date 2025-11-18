package api;

import java.util.List;
import java.util.Map;

import core.domain.Departure;
import core.domain.Ticket;
import core.usecases.BuyTicketUseCase;
import core.usecases.CancelTicketUseCase;
import core.port.out.TicketRepository;
import core.dto.TicketPurchaseRequest;

import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final BuyTicketUseCase buyUseCase;
    private final CancelTicketUseCase cancelUseCase;
    private final TicketRepository ticketRepo;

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
    }

    @DeleteMapping("/{ticketId}")
    public boolean cancel(@PathVariable String ticketId) {
        return cancelUseCase.cancel(ticketId);
    }

    @GetMapping
    public List<Ticket> list() {
        return ticketRepo.findAll();
    }

    @GetMapping("/{ticketId}")
    public Ticket get(@PathVariable String ticketId) {
        return ticketRepo.findById(ticketId);
    }
    

    }
    

    

