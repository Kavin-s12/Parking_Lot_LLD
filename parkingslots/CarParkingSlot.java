package parkingslots;

import vehicles.Vehicle;
import vehicles.VehicleType;

public class CarParkingSlot extends ParkingSlot {

    public CarParkingSlot(String slotId){
        super(slotId, VehicleType.CAR);
    }
    
    @Override
    public boolean canAccommodate(Vehicle vehicle) {
        return vehicle.getType() == VehicleType.CAR || vehicle.getType() == VehicleType.MOTORCYCLE;
    }
}