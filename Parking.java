import java.util.Arrays;
import parkingslots.CarParkingSlot;
import Floor.Floor;
import model.ParkingLot;
import strategies.NearToEntryParkingStrategy;
import tickets.Bill;
import tickets.Ticket;
import vehicles.CarVehicle;
import vehicles.Vehicle;

public class Parking {
    public static void main(String[] args) {
        System.out.println("Welcome to the Parking System!");

        ParkingLot parkingLot = new ParkingLot("PL-001");
        
        Floor floor1 = new Floor("1");
        Floor floor2 = new Floor("2");
        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        // Define Entry Gates and their preferred floors
        parkingLot.addEntryGate("Gate1", Arrays.asList("1", "2")); // Gate 1 is near Floor 1
        parkingLot.addEntryGate("Gate2", Arrays.asList("2", "1")); // Gate 2 is near Floor 2

        floor1.addParkingSlot(new CarParkingSlot("C1-01"));
        floor2.addParkingSlot(new CarParkingSlot("C2-01"));

        ParkingManager parkingManager = ParkingManager.getInstance();
        parkingManager.initialize(parkingLot);
        
        // Use the new strategy
        parkingManager.setParkingStrategy(new NearToEntryParkingStrategy());

        Vehicle car1 = new CarVehicle("KA-01-AB-1234");
        Vehicle car2 = new CarVehicle("KA-02-BC-5678");
        
        try {
            // Park car1 via Gate 1 -> Should go to Floor 1
            Ticket t1 = parkingManager.parkVehicle(car1, "Gate1");
            
            // Park car2 via Gate 2 -> Should go to Floor 2
            Ticket t2 = parkingManager.parkVehicle(car2, "Gate2");
            
            Thread.sleep(1000); 

            parkingManager.unparkVehicle(t1.getTicketId());
            parkingManager.unparkVehicle(t2.getTicketId());
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
