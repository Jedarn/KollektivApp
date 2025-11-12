package app.providers;

import core.domain.Alert;
import core.domain.AlertCategory;
import core.domain.AlertSeverity;
import shared.Mode;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class MockAlertProvider {

    public List<Alert> getAlerts() {
        LocalDateTime now = LocalDateTime.now();
        return List.of(
                new Alert(
                        "A1",
                        AlertCategory.SERVICE,
                        AlertSeverity.LOW,
                        "Vedlikehold på T-banelinje 2 i helgen",
                        now.minusHours(2),
                        List.of(Mode.METRO),
                        "M2",
                        null,
                        "Oslo"
                ),
                new Alert(
                        "A2",
                        AlertCategory.DELAY,
                        AlertSeverity.MEDIUM,
                        "Forsinkelse på buss 31 grunnet trafikk",
                        now.minusMinutes(30),
                        List.of(Mode.BUS),
                        "31",
                        "STOP:OSLO-S",
                        "Oslo"
                ),
                new Alert(
                        "A3",
                        AlertCategory.INFO,
                        AlertSeverity.INFO,
                        "Ny ruteplan trer i kraft fra mandag",
                        now.minusDays(1),
                        List.of(),
                        null,
                        null,
                        "Oslo"
                )
        );
    }
}
