package infrastructure.config;

import core.port.out.CalendarSyncPort;
import core.usecases.CreateCalendarEventUseCase;
import infrastructure.google.GoogleCalendarAdapter;
import infrastructure.google.GoogleCalendarConfig;
import com.google.api.services.calendar.Calendar;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CalendarUseCaseConfig {

    @Bean
    public CreateCalendarEventUseCase createCalendarEventUseCase(CalendarSyncPort port) {
        return new CreateCalendarEventUseCase(port); // Oppretter use case bean
    }

    @Bean
    public CalendarSyncPort calendarSyncPort() {
        // Sjekker om client_secret.json finnes før Google Calendar startes
        var loader = Thread.currentThread().getContextClassLoader();
        var secretStream = loader.getResourceAsStream("google/client_secret.json");

        if (secretStream == null) {
            System.err.println("No google/client_secret.json found; using NoOp Calendar adapter.");
            return new CalendarSyncPort() { // No-op fallback adapter
                @Override
                public core.domain.CalendarLink addEvent(String summary, String description, java.time.LocalDateTime start, java.time.LocalDateTime end) {
                    System.err.println("NoOpCalendar: addEvent called but Google Calendar not configured.");
                    return null;
                }

                @Override
                public boolean deleteEvent(String externalId) {
                    System.err.println("NoOpCalendar: deleteEvent called but Google Calendar not configured.");
                    return false;
                }

                @Override
                public java.util.List<core.dto.CalendarEventInfo> listEvents() {
                    return java.util.List.of(); // Tom liste
                }
            };
        }

        try {
            Calendar calendar = GoogleCalendarConfig.getCalendarService(); // Initialiserer Google Calendar-klient
            return new GoogleCalendarAdapter(calendar); // Ekte Google Calendar adapter
        } catch (Exception e) {
            System.err.println("Google Calendar initialization failed; using NoOp adapter: " + e.getMessage());
            return new CalendarSyncPort() { // Fallback ved feil
                @Override
                public core.domain.CalendarLink addEvent(String summary, String description, java.time.LocalDateTime start, java.time.LocalDateTime end) {
                    System.err.println("NoOpCalendar: addEvent called but Google Calendar not configured.");
                    return null;
                }

                @Override
                public boolean deleteEvent(String externalId) {
                    System.err.println("NoOpCalendar: deleteEvent called but Google Calendar not configured.");
                    return false;
                }

                @Override
                public java.util.List<core.dto.CalendarEventInfo> listEvents() {
                    return java.util.List.of();
                }
            };
        }
    }
}