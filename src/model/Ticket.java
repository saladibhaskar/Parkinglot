package model;

public class Ticket {
    private String ticketId;
    private int slotId;
    private int floorNumber;
    private VehicleType vehicleType;
    private String vehicleNumber;
    private long entryTime;
    private long exitTime;

    public Ticket(String ticketId, int slotId, int floorNumber, VehicleType vehicleType, String vehicleNumber) {
        this.ticketId = ticketId;
        this.slotId = slotId;
        this.floorNumber = floorNumber;
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.entryTime = System.currentTimeMillis();
        this.exitTime = 0;
    }

    public String getTicketId() {
        return this.ticketId;
    }

    public int getSlotId() {
        return this.slotId;
    }

    public int getFloorNumber() {
        return this.floorNumber;
    }

    public VehicleType getVehicleType() {
        return this.vehicleType;
    }

    public String getVehicleNumber() {
        return this.vehicleNumber;
    }

    public long getEntryTime() {
        return this.entryTime;
    }

    public long getExitTime() {
        return this.exitTime;
    }

    public void setExitTime(long exitTime) {
        this.exitTime = exitTime;
    }

    public long getParkingDuration() {
        if (exitTime == 0) {
            return 0;
        }
        return exitTime - entryTime;
    }
}
