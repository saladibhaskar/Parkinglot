package controller;

import dto.ParkingRequest;
import dto.TicketResponse;
import dto.SlotAvailabilityResponse;
import exception.ParkingException;
import model.VehicleType;
import service.ParkingService;
import service.ParkingServiceImpl;
import java.util.List;

public class ParkingController {
    private ParkingService parkingService;

    public ParkingController() {
        this.parkingService = new ParkingServiceImpl();
    }

    public void initializeParking(int totalFloors, int[] twoWheelerSlots, int[] fourWheelerSlots) {
        parkingService.initializeParking(totalFloors, twoWheelerSlots, fourWheelerSlots);
    }

    public TicketResponse parkVehicle(int floorNumber, VehicleType vehicleType, String vehicleNumber) 
            throws ParkingException {
        ParkingRequest request = new ParkingRequest(floorNumber, vehicleType, vehicleNumber);
        return parkingService.parkVehicle(request);
    }

    public TicketResponse unparkVehicle(String ticketId) throws ParkingException {
        return parkingService.unparkVehicle(ticketId);
    }

    public boolean checkAvailability(int floorNumber, VehicleType vehicleType) {
        return parkingService.checkAvailability(floorNumber, vehicleType);
    }

    public List<SlotAvailabilityResponse> getAllAvailability() {
        return parkingService.getAllAvailability();
    }

    public int getTotalFloors() {
        return parkingService.getTotalFloors();
    }

    public void addFloor(int twoWheelerSlots, int fourWheelerSlots) throws ParkingException {
        parkingService.addFloor(twoWheelerSlots, fourWheelerSlots);
    }
}
