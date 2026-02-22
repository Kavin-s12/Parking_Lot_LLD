package parkingslots;

import vehicles.*;

public class MotorcycleParkingSlot extends ParkingSlot {

    public MotorcycleParkingSlot(String slotId) {
        super(slotId, VehicleType.MOTORCYCLE);
    }

    @Override
    public boolean canAccommodate(Vehicle vehicle) {
        return vehicle.getType() == VehicleType.MOTORCYCLE;
    }
}