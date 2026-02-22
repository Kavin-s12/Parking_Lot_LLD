package strategies;

import java.util.List;
import java.util.Optional;
import Floor.Floor;
import model.ParkingLot;
import parkingslots.ParkingSlot;
import vehicles.Vehicle;

public class NearToEntryParkingStrategy implements ParkingStrategy {

    @Override
    public Optional<ParkingSlot> findSlot(ParkingLot parkingLot, Vehicle vehicle, String entryGateId) {
        List<String> preferredFloors = parkingLot.getFloorPreference(entryGateId);
        
        // 1. Search in preferred floors first
        for (String floorId : preferredFloors) {
            Optional<Floor> floorOpt = parkingLot.getFloor(floorId);
            if (floorOpt.isPresent()) {
                Optional<ParkingSlot> slot = findSlotInFloor(floorOpt.get(), vehicle);
                if (slot.isPresent()) {
                    return slot;
                }
            }
        }
        
        // 2. If not found (or no preference defined), search remaining floors
        for (Floor floor : parkingLot.getFloors()) {
            if (!preferredFloors.contains(floor.getFloorNumber())) {
                Optional<ParkingSlot> slot = findSlotInFloor(floor, vehicle);
                if (slot.isPresent()) {
                    return slot;
                }
            }
        }
        
        return Optional.empty();
    }
    
    private Optional<ParkingSlot> findSlotInFloor(Floor floor, Vehicle vehicle) {
        // Pass 1: Exact Match
        Optional<ParkingSlot> exactMatch = floor.getParkingSlots().stream()
                .filter(s -> !s.isOccupied() && s.getVehicleType() == vehicle.getType())
                .findFirst();
        if (exactMatch.isPresent()) return exactMatch;
        
        // Pass 2: Any Match
        return floor.findAvailableSlot(vehicle);
    }
}
