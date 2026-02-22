package strategies;

import java.util.Optional;
import model.ParkingLot;
import parkingslots.ParkingSlot;
import vehicles.Vehicle;

public interface ParkingStrategy {
    Optional<ParkingSlot> findSlot(ParkingLot parkingLot, Vehicle vehicle, String entryGateId);
}
