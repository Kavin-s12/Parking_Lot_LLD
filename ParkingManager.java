import java.util.Optional;
import java.util.UUID;
import model.ParkingLot;
import parkingslots.ParkingSlot;
import strategies.DefaultParkingStrategy;
import strategies.ParkingStrategy;
import strategies.pricing.HourlyPricingStrategy;
import strategies.pricing.PricingStrategy;
import tickets.Bill;
import tickets.Ticket;
import tickets.TicketManager;
import vehicles.Vehicle;

public class ParkingManager {
    private static volatile ParkingManager instance;
    
    private ParkingLot parkingLot;
    private final TicketManager ticketManager;
    private ParkingStrategy parkingStrategy;
    private PricingStrategy pricingStrategy;

    private ParkingManager() {
        this.ticketManager = new TicketManager();
        this.parkingStrategy = new DefaultParkingStrategy();
        this.pricingStrategy = new HourlyPricingStrategy();
    }

    public static ParkingManager getInstance() {
        if (instance == null) {
            synchronized (ParkingManager.class) {
                if (instance == null) {
                    instance = new ParkingManager();
                }
            }
        }
        return instance;
    }

    public void initialize(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public void setParkingStrategy(ParkingStrategy parkingStrategy) {
        this.parkingStrategy = parkingStrategy;
    }

    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public Ticket parkVehicle(Vehicle vehicle, String entryGateId) {
        if (parkingLot == null) {
            throw new IllegalStateException("Parking Manager is not initialized with a Parking Lot");
        }

        int attempts = 0;
        while (attempts < 3) {
            Optional<ParkingSlot> slotOpt = parkingStrategy.findSlot(parkingLot, vehicle, entryGateId);
            
            if (slotOpt.isPresent()) {
                ParkingSlot slot = slotOpt.get();
                try {
                    slot.park(vehicle);
                    Ticket ticket = ticketManager.generateTicket(vehicle, slot);
                    System.out.println("Parked vehicle " + vehicle.getLicensePlate() + " at " + slot.getSlotNumber() + " via " + entryGateId);
                    return ticket;
                } catch (IllegalStateException e) {
                    System.out.println("Slot " + slot.getSlotNumber() + " taken, retrying...");
                    attempts++;
                } catch (Exception e) {
                    throw new RuntimeException("Failed to park vehicle: " + e.getMessage());
                }
            } else {
                break;
            }
        }
        throw new RuntimeException("No available parking slot for vehicle: " + vehicle.getLicensePlate());
    }

    public Bill unparkVehicle(String ticketId) {
        Ticket ticket = ticketManager.getTicket(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid ticket ID: " + ticketId);
        }

        ParkingSlot slot = ticket.getParkingSlot();
        
        if (slot.isOccupied() && slot.getVehicle().equals(ticket.getVehicle())) {
            slot.vacate();
            
            double amount = pricingStrategy.calculateAmount(ticket);
            Bill bill = new Bill(UUID.randomUUID().toString(), ticket, amount);
            
            ticketManager.removeTicket(ticketId);
            System.out.println("Unparked vehicle " + ticket.getVehicle().getLicensePlate() + ". Bill Amount: " + amount);
            return bill;
        }
        
        throw new RuntimeException("Vehicle not found in slot: " + slot.getSlotNumber());
    }
}
