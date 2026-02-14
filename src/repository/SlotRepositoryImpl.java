package repository;

import model.Slot;
import model.VehicleType;
import java.util.*;

public class SlotRepositoryImpl implements SlotRepository {
    private Map<Integer, List<Slot>> slotsByFloor;

    public SlotRepositoryImpl() {
        this.slotsByFloor = new HashMap<>();
    }

    @Override
    public void addSlot(Slot slot) {
        int floorNumber = slot.getFloorNumber();
        slotsByFloor.computeIfAbsent(floorNumber, k -> new ArrayList<>()).add(slot);
    }

    @Override
    public Slot findVacantSlot(int floorNumber, VehicleType vehicleType) {
        List<Slot> slots = slotsByFloor.get(floorNumber);
        if (slots == null) {
            return null;
        }

        for (Slot slot : slots) {
            if (!slot.isOccupied() && slot.getSupportedVehicleType() == vehicleType) {
                return slot;
            }
        }
        return null;
    }

    @Override
    public Slot findSlotById(int floorNumber, int slotId) {
        List<Slot> slots = slotsByFloor.get(floorNumber);
        if (slots == null) {
            return null;
        }

        for (Slot slot : slots) {
            if (slot.getSlotId() == slotId) {
                return slot;
            }
        }
        return null;
    }

    @Override
    public List<Slot> getAllSlotsByFloor(int floorNumber) {
        return slotsByFloor.getOrDefault(floorNumber, new ArrayList<>());
    }

    @Override
    public int countAvailableSlots(int floorNumber, VehicleType vehicleType) {
        List<Slot> slots = slotsByFloor.get(floorNumber);
        if (slots == null) {
            return 0;
        }

        int count = 0;
        for (Slot slot : slots) {
            if (!slot.isOccupied() && slot.getSupportedVehicleType() == vehicleType) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int countTotalSlots(int floorNumber, VehicleType vehicleType) {
        List<Slot> slots = slotsByFloor.get(floorNumber);
        if (slots == null) {
            return 0;
        }

        int count = 0;
        for (Slot slot : slots) {
            if (slot.getSupportedVehicleType() == vehicleType) {
                count++;
            }
        }
        return count;
    }
}
