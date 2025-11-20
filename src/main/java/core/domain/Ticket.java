package core.domain;

import java.util.UUID;

public class Ticket {

    private final String id;          // Unik billett-ID
    private final float price;        // Pris på billetten
    private final String route;       // Ruteinfo (f.eks. Oslo → Campus)
    private final int seatNumber;     // Setenummer
    private String calendarEventId;   // Google Calendar-event knyttet til billetten

    public Ticket(float price, String route, int seatNumber) {
        this.id = UUID.randomUUID().toString(); // Genererer unik ID automatisk
        this.price = price;
        this.route = route;
        this.seatNumber = seatNumber;
    }

    // Enkle getters
    public String getId() {
         return id; }
         
    public float getPrice() {
         return price; }

    public String getRoute() { 
        return route; }

    public int getSeatNumber() {
         return seatNumber; }

    public String getCalendarEventId() { return calendarEventId; }

    public void setCalendarEventId(String calendarEventId) {
        this.calendarEventId = calendarEventId; // Lagrer kalender-ID på billetten
    }
}

