package app;

import org.junit.jupiter.api.Test;

import core.domain.PaymentMethod;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentMethodTest {
    @Test
    void constructorAndGetters_work() {
        PaymentMethod pm = new PaymentMethod("pm1", "Vipps", true);
        assertEquals("pm1", pm.getId());
        assertEquals("Vipps", pm.getDisplayName());
        assertTrue(pm.isActive());
    }
}
