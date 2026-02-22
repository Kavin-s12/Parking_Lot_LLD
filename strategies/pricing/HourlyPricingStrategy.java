package strategies.pricing;

import java.time.Duration;
import java.time.LocalDateTime;
import tickets.Ticket;
import vehicles.VehicleType;

public class HourlyPricingStrategy implements PricingStrategy {
    
    @Override
    public double calculateAmount(Ticket ticket) {
        LocalDateTime entryTime = ticket.getEntryTime();
        LocalDateTime exitTime = LocalDateTime.now();
        long hours = Duration.between(entryTime, exitTime).toHours();
        if (hours == 0) hours = 1; // Minimum 1 hour charge

        double ratePerHour = getRate(ticket.getVehicle().getType());
        return hours * ratePerHour;
    }

    private double getRate(VehicleType type) {
        switch (type) {
            case MOTORCYCLE: return 10.0;
            case CAR: return 20.0;
            case TRUCK: return 50.0;
            default: return 20.0;
        }
    }
}
