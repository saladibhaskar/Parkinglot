package repository;

import model.Slot;
import model.VehicleType;
import java.util.List;

public interface SlotRepository {
    void addSlot(Slot slot);
    Slot findVacantSlot(int floorNumber, VehicleType vehicleType);
    Slot findSlotById(int floorNumber, int slotId);
    List<Slot> getAllSlotsByFloor(int floorNumber);
    int countAvailableSlots(int floorNumber, VehicleType vehicleType);
    int countTotalSlots(int floorNumber, VehicleType vehicleType);
}
