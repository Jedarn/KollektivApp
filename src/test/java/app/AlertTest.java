package app;

import org.junit.jupiter.api.Test;

import core.domain.Alert;
import core.domain.AlertCategory;
import core.domain.AlertSeverity;
import java.util.List;
import java.time.LocalDateTime;
import shared.Mode;

import static org.junit.jupiter.api.Assertions.*;

public class AlertTest {
    @Test
    void fullConstructor_setsAllFieldsCorrectly() {
        LocalDateTime now = LocalDateTime.of(2025, 10, 16,20,0);

        Alert a = new Alert("A1", AlertCategory.DELAY, AlertSeverity.HIGH, "Bus delayed", now, List.of(Mode.BUS), "31", "200", "Oslo" );

        assertEquals("A1", a.getId());
        assertEquals(AlertCategory.DELAY, a.getCategory());
        assertEquals(AlertSeverity.HIGH, a.getSeverity());
        assertEquals("Bus delayed", a.getMessage());
        assertEquals(now, a.getCreatedAt());
        assertEquals(List.of(Mode.BUS), a.getModes());
        assertEquals("31", a.getLine());
        assertEquals("200", a.getStopId());
        assertEquals("Oslo", a.getRegion());
    }

    @Test
    void shortConstructor_defaultsOptionalFields() {
        LocalDateTime now = LocalDateTime.of(2025, 10, 16, 20, 0);

        Alert a = new Alert("A2", AlertCategory.INFO, AlertSeverity.LOW, "System info", now);

        assertEquals("A2", a.getId());
        assertEquals(AlertCategory.INFO, a.getCategory());
        assertEquals(AlertSeverity.LOW, a.getSeverity());
        assertEquals("System info", a.getMessage());
        assertEquals(now, a.getCreatedAt());

        // Defaults
        assertTrue(a.getModes().isEmpty());
        assertNull(a.getLine());
        assertNull(a.getStopId());
        assertNull(a.getRegion());

    }

    @Test
    void messageOnlyConstructor_worksCorrectly() {
        Alert a = new Alert("A3", "Simple message");

        assertEquals("A3", a.getId());
        assertEquals("Simple message", a.getMessage());
        assertEquals(AlertCategory.INFO, a.getCategory());
        assertEquals(AlertSeverity.LOW, a.getSeverity());

        assertTrue(a.getModes().isEmpty());
        assertNull(a.getLine());
        assertNull(a.getStopId());
        assertNull(a.getRegion());
        assertNotNull(a.getCreatedAt());
    }
}
