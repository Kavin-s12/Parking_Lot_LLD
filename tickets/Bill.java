package tickets;

import java.time.LocalDateTime;

public class Bill {
    private final String billId;
    private final Ticket ticket;
    private final double amount;
    private final LocalDateTime exitTime;

    public Bill(String billId, Ticket ticket, double amount) {
        this.billId = billId;
        this.ticket = ticket;
        this.amount = amount;
        this.exitTime = LocalDateTime.now();
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "billId='" + billId + '\'' +
                ", amount=" + amount +
                ", vehicle=" + ticket.getVehicle().getLicensePlate() +
                '}';
    }
}
