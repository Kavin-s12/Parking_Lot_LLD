package tickets;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import parkingslots.ParkingSlot;
import vehicles.Vehicle;

public class TicketManager {
    private final Map<String, Ticket> activeTickets = new ConcurrentHashMap<>();

    public Ticket generateTicket(Vehicle vehicle, ParkingSlot slot) {
        String ticketId = UUID.randomUUID().toString();
        Ticket ticket = new Ticket(ticketId, vehicle, slot);
        activeTickets.put(ticketId, ticket);
        return ticket;
    }

    public Ticket getTicket(String ticketId) {
        return activeTickets.get(ticketId);
    }

    public boolean validateTicket(String ticketId) {
        return activeTickets.containsKey(ticketId);
    }

    public void removeTicket(String ticketId) {
        activeTickets.remove(ticketId);
    }
}
