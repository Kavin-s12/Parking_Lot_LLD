package Floor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import parkingslots.ParkingSlot;
import vehicles.Vehicle;

public class Floor {
    private final String floorNumber;
    private final List<ParkingSlot> parkingSlots;

    public Floor(String floorNumber) {
        this.floorNumber = floorNumber;
        this.parkingSlots = new ArrayList<>();
    }

    public String getFloorNumber() {
        return floorNumber;
    }

    public void addParkingSlot(ParkingSlot slot) {
        this.parkingSlots.add(slot);
    }

    public Optional<ParkingSlot> findAvailableSlot(Vehicle vehicle) {
        return parkingSlots.stream()
                .filter(slot -> !slot.isOccupied() && slot.canAccommodate(vehicle))
                .findFirst();
    }

    public Optional<ParkingSlot> getSlot(String slotNumber) {
        return parkingSlots.stream()
                .filter(slot -> slot.getSlotNumber().equals(slotNumber))
                .findFirst();
    }
}
