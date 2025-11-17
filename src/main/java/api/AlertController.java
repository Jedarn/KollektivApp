package api;

/**
Mock-endepunkt for varsler, brukt uten ekstern datakilde.
 */

import core.domain.Alert;
import core.domain.AlertCategory;
import core.domain.AlertSeverity;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    @GetMapping
    public List<Alert> getAllAlerts() {
        return List.of(
            new Alert("A1", AlertCategory.SERVICE, AlertSeverity.LOW, "Vedlikehold på T-banelinje 2 i helgen", LocalDateTime.now().minusHours(2)),
            new Alert("A2", AlertCategory.DELAY, AlertSeverity.MEDIUM, "Forsinkelse på buss 31 grunnet trafikk", LocalDateTime.now().minusMinutes(45) ),
            new Alert("A3", AlertCategory.INFO, AlertSeverity.INFO, "Ny ruteplan trer i kraft fra mandag", LocalDateTime.now().minusHours(5))
        );
    }
    
}
