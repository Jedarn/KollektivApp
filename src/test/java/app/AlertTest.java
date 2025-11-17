package app;

import org.junit.jupiter.api.Test;

import core.domain.Alert;
import core.domain.AlertCategory;
import core.domain.AlertSeverity;

import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class AlertTest {
    @Test
    void constructorAndGetters_work() {
        // Oppretter et Alert-objekt med faste verdier
        Alert a = new Alert("id1", AlertCategory.SYSTEM, AlertSeverity.WARN, "msg", LocalDateTime.of(2025,10,16,20,0));
        // Verifiserer at alle feltene settes riktig
        assertEquals("id1", a.getId());
        assertEquals(AlertCategory.SYSTEM, a.getCategory());
        assertEquals(AlertSeverity.WARN, a.getSeverity());
        assertEquals("msg", a.getMessage());
        assertEquals(2025, a.getCreatedAt().getYear());
    }
}
