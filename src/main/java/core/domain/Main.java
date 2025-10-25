package core.domain;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Alert a = new Alert("1", AlertCategory.SERVICE, AlertSeverity.INFO, "Starter app", LocalDateTime.now());
        System.out.println("OK: " + a.getMessage());
    }
}
