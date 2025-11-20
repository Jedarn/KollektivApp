package app;

import core.domain.Alert;
import core.domain.AlertCategory;
import core.domain.AlertSeverity;
import org.junit.jupiter.api.Test;
import api.AlertController;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AlertControllerTest {

    static class TestAlertProvider extends app.providers.MockAlertProvider {
        private final List<Alert> customAlerts;

        TestAlertProvider(List<Alert> alerts) {
            this.customAlerts = alerts;
        }

        @Override
        public List<Alert> getAlerts() {
            return customAlerts;
        }
    }

    @Test
    void returnsAlertsFromProvider() {

        Alert alert = new Alert(
                "1",
                AlertCategory.INFO,
                AlertSeverity.LOW,
                "msg",
                LocalDateTime.now()
        );

        // Use custom provider that overrides getAlerts()
        TestAlertProvider provider = new TestAlertProvider(List.of(alert));

        AlertController controller = new AlertController(provider);

        List<Alert> alerts = controller.getAlerts();

        assertEquals(1, alerts.size());
        assertEquals("1", alerts.get(0).getId());
        assertEquals("msg", alerts.get(0).getMessage());
    }
}


