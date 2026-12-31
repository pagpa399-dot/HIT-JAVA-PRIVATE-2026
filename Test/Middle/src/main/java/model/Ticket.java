package model;

public class Ticket {
    private String id;
    private String seatCode;
    private String customerName;
    private TicketType ticketType;
    private double basePrice;
    private double finalPrice;

    public Ticket(String seatCode, String name, TicketType ticketType, double basePrice) {

        this.seatCode = seatCode;
        this.customerName = name;
        this.ticketType = ticketType;
        this.basePrice = basePrice;
        this.finalPrice = ticketType.calculatePrice(basePrice);
    }

    public Ticket(String id, String seatCode, String customerName, TicketType ticketType, double basePrice, double finalPrice) {

        this.id = id;
        this.seatCode = seatCode;
        this.customerName = customerName;
        this.ticketType = ticketType;
        this.basePrice = basePrice;
        this.finalPrice = finalPrice;
    }

    public String getId() {
        return id;
    }

    public String getSeatCode() {
        return seatCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public TicketType getTicketType() {
        return ticketType;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id='" + id + '\'' +
                ", seatCode='" + seatCode + '\'' +
                ", customerName='" + customerName + '\'' +
                ", ticketType=" + ticketType +
                ", basePrice=" + basePrice +
                ", finalPrice=" + finalPrice +
                '}';
    }
}
