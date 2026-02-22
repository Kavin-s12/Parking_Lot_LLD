package parkingslots;

import vehicles.Vehicle;
import vehicles.VehicleType;

public class  TruckParkingSlot extends ParkingSlot {

    public TruckParkingSlot(String slotId) {
        super(slotId, VehicleType.TRUCK);
    }

    @Override
    public boolean canAccommodate(Vehicle vehicle) {
        // Truck slots can accommodate Trucks, Cars, and Motorcycles
        return vehicle.getType() == VehicleType.TRUCK || 
               vehicle.getType() == VehicleType.CAR || 
               vehicle.getType() == VehicleType.MOTORCYCLE;
    }
}
