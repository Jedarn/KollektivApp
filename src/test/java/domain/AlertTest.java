package domain;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class AlertTest {
    @Test
    void constructorAndGetters_work() {
        Alert a = new Alert("id1", AlertCategory.SYSTEM, AlertSeverity.WARN, "msg", LocalDateTime.of(2025,10,16,20,0));
        assertEquals("id1", a.getId());
        assertEquals(AlertCategory.SYSTEM, a.getCategory());
        assertEquals(AlertSeverity.WARN, a.getSeverity());
        assertEquals("msg", a.getMessage());
        assertEquals(2025, a.getCreatedAt().getYear());
    }
}
