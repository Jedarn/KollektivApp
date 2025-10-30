package core.dto;

public class GetSeatAvailabilityRequest {
    private final String legId; // må referere til en lagret Leg i DB
    private final int availableSeats; // hvor mange seter som er tilgjengelig på et kjøretøy

    public GetSeatAvailabilityRequest(String legId, int availableSeats) {
        this.legId = legId;
        this.availableSeats = availableSeats;
    }

    public String getLegId() {
        return legId;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}
