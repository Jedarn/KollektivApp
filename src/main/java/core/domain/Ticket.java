package core.domain;
public class Ticket {

    private String ticketId;
    private float price;
    private String qrCode;
    private int providerId;
    private int seats; // hvor mange seter som blir brukt

    public Ticket(String ticketId, float price, String qrCode, int providerId, int seats) {
        this.ticketId = ticketId;
        this.price = price;
        this.qrCode = qrCode;
        this.providerId = providerId;
        this.seats = seats;
    }

    public Ticket(float price, String qrCode, int providerId, int seats) {
        this.price = price;
        this.qrCode = qrCode;
        this.providerId = providerId;
        this.seats = seats;
    }

    public String getTicketId() {
        return ticketId;
    }

    public float getPrice() {
        return price;
    }

    public String getQrCode() {
        return qrCode;
    }

    public int getProviderId() {
        return providerId;
    }

    public int getSeats() {
        return seats;
    }
}
