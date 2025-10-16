package domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProviderTest {
    @Test
    void constructorAndGetters_work() {
        Provider p = new Provider("p1", "Ruter", ProviderType.RUTER, true);
        assertEquals("p1", p.getId());
        assertEquals("Ruter", p.getName());
        assertEquals(ProviderType.RUTER, p.getType());
        assertTrue(p.isActive());
    }
}
