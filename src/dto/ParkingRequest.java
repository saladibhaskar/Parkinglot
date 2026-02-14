package dto;

import model.VehicleType;

public class ParkingRequest {
    private int floorNumber;
    private VehicleType vehicleType;
    private String vehicleNumber;

    public ParkingRequest(int floorNumber, VehicleType vehicleType, String vehicleNumber) {
        this.floorNumber = floorNumber;
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }
}
