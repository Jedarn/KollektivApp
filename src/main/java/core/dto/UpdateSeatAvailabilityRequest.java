package core.dto;

public class UpdateSeatAvailabilityRequest {
    private final String legId; // må referere til en lagret Leg i DB
    private final int seatsToOccupy; // hvor mange seter som skal okkuperes

    public UpdateSeatAvailabilityRequest(String legId, int seatsToOccupy) {
        this.legId = legId;
        this.seatsToOccupy = seatsToOccupy;
    }

    public String getLegId() {
        return legId;
    }

    public int getSeatsToOccupy() {
        return seatsToOccupy;
    }
}
