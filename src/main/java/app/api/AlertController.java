package app.api;

/**
REST-endepunkt for henting av varsler fra mocken.
 */

import app.providers.MockAlertProvider;
import core.domain.Alert;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    private final MockAlertProvider alertProvider;

    public AlertController(MockAlertProvider alertProvider) {
        this.alertProvider = alertProvider;
    }

    @GetMapping
    public List<Alert> getAlerts() {
        return alertProvider.getAlerts();
    }
}
