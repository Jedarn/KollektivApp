package core.domain;

import java.util.UUID;

public class Ticket {

    private final String id;
    private final float price;
    private final String route;
    private final int seatNumber;

    private String calendarEventId;

    public Ticket(float price, String route, int seatNumber) {
        this.id = UUID.randomUUID().toString();
        this.price = price;
        this.route = route;
        this.seatNumber = seatNumber;
    }

    public String getId() { return id; }
    public float getPrice() { return price; }
    public String getRoute() { return route; }
    public int getSeatNumber() { return seatNumber; }



      public String getCalendarEventId() {
        return calendarEventId;
    }

    
    public void setCalendarEventId(String calendarEventId) {
        this.calendarEventId = calendarEventId;
    }
}
