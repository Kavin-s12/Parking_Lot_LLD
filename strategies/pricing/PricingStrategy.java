package strategies.pricing;

import tickets.Ticket;

public interface PricingStrategy {
    double calculateAmount(Ticket ticket);
}
