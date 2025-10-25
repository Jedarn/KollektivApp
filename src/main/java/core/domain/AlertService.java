package core.domain;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import shared.Mode;




public class AlertService {

    public List<Alert> filterAlertsForUser(List<Alert> all,
                                           AlertSubscription sub,
                                           EnumSet<Mode> userAllowedModes) {
        List<Alert> out = new ArrayList<>();

        for (Alert a : all) {

            // hvilke modes?

            if (!a.getModes().isEmpty()) {
                boolean anyModeOk = a.getModes().stream().anyMatch(userAllowedModes::contains);
                if (!anyModeOk) continue;
            } else {

                
                if (userAllowedModes.isEmpty()) continue;
            }

            //  spesifike linjer?

            if (!sub.getLines().isEmpty()) {
                if (a.getLine() == null || !sub.getLines().contains(a.getLine())) continue;
            }

            // 3) spesifike stopp?
            if (!sub.getStopIds().isEmpty()) {
                if (a.getStopId() == null || !sub.getStopIds().contains(a.getStopId())) continue;
            }

            out.add(a);
        }

        return out;
    }
}
