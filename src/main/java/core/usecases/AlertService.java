package core.usecases;

import core.domain.Alert;
import core.domain.AlertSubscription;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import shared.Mode;

/**
 * Application service responsible for filtering alerts according to a user's
 * notification subscription and the modes that are currently allowed.
 */
public class AlertService {

    public List<Alert> filterAlertsForUser(
            List<Alert> allAlerts,
            AlertSubscription subscription,
            EnumSet<Mode> userAllowedModes
    ) {
        List<Alert> result = new ArrayList<>();

        for (Alert alert : allAlerts) {
            if (!alert.getModes().isEmpty()) {
                boolean anyModeAllowed = alert.getModes()
                        .stream()
                        .anyMatch(userAllowedModes::contains);
                if (!anyModeAllowed) {
                    continue;
                }
            } else if (userAllowedModes.isEmpty()) {
                continue;
            }

            if (!subscription.getLines().isEmpty()) {
                String line = alert.getLine();
                if (line == null || !subscription.getLines().contains(line)) {
                    continue;
                }
            }

            if (!subscription.getStopIds().isEmpty()) {
                String stopId = alert.getStopId();
                if (stopId == null || !subscription.getStopIds().contains(stopId)) {
                    continue;
                }
            }

            result.add(alert);
        }

        return result;
    }
}
