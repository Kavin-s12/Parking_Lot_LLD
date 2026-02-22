package parkingslots;

import java.util.concurrent.atomic.AtomicBoolean;
import vehicles.Vehicle;
import vehicles.VehicleType;

public abstract class ParkingSlot {
    private final String slotNumber;
    private final VehicleType vehicleType;
    private final AtomicBoolean isOccupied;
    private volatile Vehicle vehicle;

    public ParkingSlot(String slotNumber, VehicleType vehicleType) {
        this.slotNumber = slotNumber;
        this.vehicleType = vehicleType;
        this.isOccupied = new AtomicBoolean(false);
        this.vehicle = null;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public boolean isOccupied() {
        return isOccupied.get();
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void park(Vehicle vehicle) {
        if (!canAccommodate(vehicle)) {
            throw new IllegalArgumentException("Vehicle type not supported for this slot");
        }
        
        if (!isOccupied.compareAndSet(false, true)) {
            throw new IllegalStateException("Slot is already occupied");
        }
        this.vehicle = vehicle;
    }

    public void vacate() {
        this.vehicle = null;
        isOccupied.set(false);
    }

    public abstract boolean canAccommodate(Vehicle vehicle);
}
