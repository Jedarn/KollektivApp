package no.gruppe13.kollektiv.domain;

public class Ticket {

    private String ticketId;
    private float price;
    private String qrCode;
    private int providerId;

    public Ticket(String ticketId, float price, String qrCode, int providerId) {
        this.ticketId = ticketId;
        this.price = price;
        this.qrCode = qrCode;
        this.providerId = providerId;
    }

    public Ticket(float price, String qrCode, int providerId) {
        this.price = price;
        this.qrCode = qrCode;
        this.providerId = providerId;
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
