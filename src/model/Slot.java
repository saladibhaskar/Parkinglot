package model;

public class Slot {
    private int slotId;
    private VehicleType supportedVehicleType;
    private boolean isOccupied;
    private int floorNumber;

    public Slot(int slotId, VehicleType supportedVehicleType, int floorNumber) {
        this.slotId = slotId;
        this.supportedVehicleType = supportedVehicleType;
        this.floorNumber = floorNumber;
        this.isOccupied = false;
    }

    public int getSlotId() {
        return this.slotId;
    }

    public VehicleType getSupportedVehicleType() {
        return this.supportedVehicleType;
    }

    public boolean isOccupied() {
        return this.isOccupied;
    }

    public void setOccupied(boolean occupied) {
        this.isOccupied = occupied;
    }

    public int getFloorNumber() {
        return this.floorNumber;
    }
}
