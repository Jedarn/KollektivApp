package core.domain;

import java.util.Objects;

public final class SeatAvailability {
    private final String tripId;
    private final int capacity;
    private final int occupied;

    public SeatAvailability(String tripId, int capacity, int occupied) {
        if (capacity < 0 || occupied < 0 || occupied > capacity) {
            throw new IllegalArgumentException("Invalid seat numbers");
        }
        this.tripId = Objects.requireNonNull(tripId);
        this.capacity = capacity;
        this.occupied = occupied;
    }

    public String getTripId() { return tripId; }
    public int getCapacity() { return capacity; }
    public int getOccupied() { return occupied; }
    public int getAvailable() { return capacity - occupied; }

    public double getLoadFactor() {
        return capacity == 0 ? 0.0 : (double) occupied / (double) capacity;
    }
}