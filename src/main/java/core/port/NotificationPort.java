package core.port;

import core.domain.Alert;

public interface NotificationPort {
    /**
     * Send a notification to a user about an alert.
     * Adapteren (e-post, push, sms, osv.) implementerer dette.
     */
    void notify(String userId, Alert alert) throws Exception;
}
