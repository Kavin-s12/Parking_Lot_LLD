package strategies;

import java.util.Optional;
import Floor.Floor;
import model.ParkingLot;
import parkingslots.ParkingSlot;
import vehicles.Vehicle;

public class DefaultParkingStrategy implements ParkingStrategy {
    @Override
    public Optional<ParkingSlot> findSlot(ParkingLot parkingLot, Vehicle vehicle, String entryGateId) {
        // Pass 1: Find Exact Match
        for (Floor floor : parkingLot.getFloors()) {
            Optional<ParkingSlot> slot = floor.getParkingSlots().stream()
                .filter(s -> !s.isOccupied() && s.getVehicleType() == vehicle.getType())
                .findFirst();
            
            if (slot.isPresent()) {
                return slot;
            }
        }

        // Pass 2: Find Any Match
        for (Floor floor : parkingLot.getFloors()) {
            Optional<ParkingSlot> slot = floor.findAvailableSlot(vehicle);
            if (slot.isPresent()) {
                return slot;
            }
        }

        return Optional.empty();
    }
}
