package core.dto;

/**
Forespørsel for reisesøk, med fra–til-stopp og ønsket ankomsttid.
 */

import java.time.LocalDateTime;

public class JourneyRequest {
    private final String fromStopId;
    private final String toStopId;
    private final LocalDateTime arrivalTime;

    public JourneyRequest(String fromStopId, String toStopId, LocalDateTime arrivalTime) {
        this.fromStopId = fromStopId;
        this.toStopId = toStopId;
        this.arrivalTime = arrivalTime;
    }

    public String getFromStopId() { 
        return fromStopId; }
        
    public String getToStopId() { 
        return toStopId; }

    public LocalDateTime getArrivalTime() {
         return arrivalTime; }
}