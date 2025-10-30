package core.domain;

import java.time.LocalDateTime;

import shared.Mode;

// Enkelt objekt som beskriver en avgang.
public class Departure {
    private String departureId;
    private final Mode mode;              // buss, tog, ...
    private final String line;            // linjenummer, f.eks. "31"
    private final String destination;     // retning/sluttstopp
    private final LocalDateTime plannedTime; // planlagt tid
    private final int delayMinutes;       // forsinkelse i min
    private final int availableSeats; // mengden tilgjengelige seter

    public Departure(String departureId, Mode mode, String line, String destination, LocalDateTime plannedTime, int delayMinutes, int availableSeats) {
        this.departureId = departureId;
        this.mode = mode;
        this.line = line;
        this.destination = destination;
        this.plannedTime = plannedTime;
        this.delayMinutes = delayMinutes;
        this.availableSeats = availableSeats;
    }

    public Departure(Mode mode, String line, String destination,
                     LocalDateTime plannedTime, int delayMinutes, int availableSeats) {
        this.mode = mode;
        this.line = line;
        this.destination = destination;
        this.plannedTime = plannedTime;
        this.delayMinutes = delayMinutes;
        this.availableSeats = availableSeats;
    }

    public String getDepartureId() {
        return departureId;
    }
    public Mode getMode() { return mode; }
    public String getLine() { return line; }
    public String getDestination() { return destination; }
    public LocalDateTime getPlannedTime() { return plannedTime; }
    public int getDelayMinutes() { return delayMinutes; }

    public int getAvailableSeats() {
        return availableSeats;
    }
}