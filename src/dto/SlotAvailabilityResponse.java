package dto;

import model.VehicleType;

public class SlotAvailabilityResponse {
    private int floorNumber;
    private int twoWheelerAvailable;
    private int twoWheelerTotal;
    private int fourWheelerAvailable;
    private int fourWheelerTotal;

    public SlotAvailabilityResponse(int floorNumber, int twoWheelerAvailable, int twoWheelerTotal,
                                     int fourWheelerAvailable, int fourWheelerTotal) {
        this.floorNumber = floorNumber;
        this.twoWheelerAvailable = twoWheelerAvailable;
        this.twoWheelerTotal = twoWheelerTotal;
        this.fourWheelerAvailable = fourWheelerAvailable;
        this.fourWheelerTotal = fourWheelerTotal;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public int getTwoWheelerAvailable() {
        return twoWheelerAvailable;
    }

    public int getTwoWheelerTotal() {
        return twoWheelerTotal;
    }

    public int getFourWheelerAvailable() {
        return fourWheelerAvailable;
    }

    public int getFourWheelerTotal() {
        return fourWheelerTotal;
    }

    public String formatForDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("Floor ").append(floorNumber).append("\n");
        sb.append("  Two Wheeler: ").append(twoWheelerAvailable).append("/").append(twoWheelerTotal).append(" available\n");
        sb.append("  Four Wheeler: ").append(fourWheelerAvailable).append("/").append(fourWheelerTotal).append(" available");
        return sb.toString();
    }
}
