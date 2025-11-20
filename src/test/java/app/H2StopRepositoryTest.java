package app;

import core.domain.Stop;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import infrastructure.db.H2DatabaseInitializer;
import infrastructure.db.H2StopRepository;


public class H2StopRepositoryTest {

    @Test

    void loadsStopsFromDatabase() {
        H2DatabaseInitializer.init();
        H2StopRepository repo = new H2StopRepository();

        List<Stop> stops = repo.findAll();

        assertFalse(stops.isEmpty());
        assertNotNull(repo.findById(stops.get(0).getId()));
    }
    
}
