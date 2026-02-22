package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import Floor.Floor;
import parkingslots.ParkingSlot;

public class ParkingLot {
    private final String id;
    private final List<Floor> floors;
    // Map Entry Gate ID to a list of Floor IDs in order of proximity
    private final Map<String, List<String>> entryGateFloorMap; 

    public ParkingLot(String id) {
        this.id = id;
        this.floors = new ArrayList<>();
        this.entryGateFloorMap = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public List<Floor> getFloors() {
        return floors;
    }
    
    public void addEntryGate(String gateId, List<String> floorPreference) {
        entryGateFloorMap.put(gateId, floorPreference);
    }
    
    public List<String> getFloorPreference(String gateId) {
        return entryGateFloorMap.getOrDefault(gateId, new ArrayList<>());
    }
    
    public Optional<Floor> getFloor(String floorId) {
        return floors.stream().filter(f -> f.getFloorNumber().equals(floorId)).findFirst();
    }

    public Optional<ParkingSlot> getSlot(String slotNumber) {
        for (Floor floor : floors) {
            Optional<ParkingSlot> slot = floor.getSlot(slotNumber);
            if (slot.isPresent()) {
                return slot;
            }
        }
        return Optional.empty();
    }
}
