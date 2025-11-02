package core.domain;

/**
 * Represents a purchased ticket tied to a specific provider.
 */
public class Ticket {
    private final String ticketId;
    private final float price;
    private final String qrCode;
    private final int providerId;

    public Ticket(String ticketId, float price, String qrCode, int providerId) {
        this.ticketId = ticketId;
        this.price = price;
        this.qrCode = qrCode;
        this.providerId = providerId;
    }

    public Ticket(float price, String qrCode, int providerId) {
        this(null, price, qrCode, providerId);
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
}
