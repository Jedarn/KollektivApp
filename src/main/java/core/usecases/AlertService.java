package core.usecases;

import core.domain.Alert;
import core.domain.AlertSubscription;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import shared.Mode;

/**
 *
 * - Brukeren får kun relevante varsler
 * - Varsler filtreres på: modus, linje og stopp
 * - Håndterer manglende data (feilhåndtering)
 */
public class AlertService {

    /**
     * Filtrerer alle tilgjengelige varsler i henhold til brukerens preferanser.
     *
     * @param allAlerts        alle varsler som finnes i systemet
     * @param subscription     brukerens abonnement (linjer, stopp, moduser)
     * @param userAllowedModes hvilke moduser brukeren har valgt å få varsler om
     * @return liste med varsler som er relevante for brukeren
     */
    public List<Alert> filterAlertsForUser(
            List<Alert> allAlerts,
            AlertSubscription subscription,
            EnumSet<Mode> userAllowedModes
    ) {
        List<Alert> result = new ArrayList<>();

        for (Alert alert : allAlerts) {

            // --- 1) Filtrer på modus ---

            // Har spesifikke transportmoduser knyttet til seg,
            // sjekk om minst én av disse er tillatt for brukeren.
            if (!alert.getModes().isEmpty()) {
                boolean anyModeAllowed = alert.getModes()
                        .stream()
                        .anyMatch(userAllowedModes::contains);

                // Ingen av modusene er relevante => hopp over varselet
                if (!anyModeAllowed) {
                    continue;
                }
            }

            else if (userAllowedModes.isEmpty()) {
                continue;
            }


            // --- 2) Filtrering av linjer ---
            // Hvis brukeren har valgt spesifikke linjer å følge,
            // må varselet gjelde en av disse linjene.
            if (!subscription.getLines().isEmpty()) {
                String line = alert.getLine();

                // Feilhåndtering: linje mangler eller passer ikke brukerens valg
                if (line == null || !subscription.getLines().contains(line)) {
                    continue;
                }
            }


            // --- 3) Filtrer på stopp ---
            // Hvis brukeren har valgt spesifikke stopp å følge,
            // må varselet gjelde ett av disse stoppene.
            if (!subscription.getStopIds().isEmpty()) {
                String stopId = alert.getStopId();

                // Feilhåndtering: manglende stoppId eller ikke relevant
                if (stopId == null || !subscription.getStopIds().contains(stopId)) {
                    continue;
                }
            }

            // Alle tester passerte → alert er relevant
            result.add(alert);
        }

        return result;
    }
}
