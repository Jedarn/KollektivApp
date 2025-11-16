package app;

import core.domain.Stop;
import core.port.out.SeatAvailabilityPort;
import core.usecases.DeparturesService;
import core.usecases.GetSeatAvailabilityUseCase;
import core.usecases.StopSearchService;
import infrastructure.db.MockStopRepository;
import infrastructure.db.SeatAvailabilityMockAdapter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FlowMockTest {

    @Test
    void mockedFlowStopDepartureSeatAvailabilityTest() {
        StopSearchService stopSearchService = new StopSearchService(new MockStopRepository());
        DeparturesService departuresService = new DeparturesService();
        SeatAvailabilityPort SeatAvailabilityMockAdapter = new SeatAvailabilityMockAdapter();

        GetSeatAvailabilityUseCase seatAvailabilityUseCase = new GetSeatAvailabilityUseCase(SeatAvailabilityMockAdapter);


    }
}
