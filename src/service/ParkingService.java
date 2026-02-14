package service;

import dto.ParkingRequest;
import dto.TicketResponse;
import dto.SlotAvailabilityResponse;
import exception.ParkingException;
import model.VehicleType;
import java.util.List;

public interface ParkingService {//interface for parking 

    //this method is implemented in ParkingServiceImpl class and is used to initialize the parking lot with the given number of floors and slots for two wheelers and four wheelers
    void initializeParking(int totalFloors, int[] twoWheelerSlots, int[] fourWheelerSlots);

    TicketResponse parkVehicle(ParkingRequest request) throws ParkingException;

    TicketResponse unparkVehicle(String ticketId) throws ParkingException;

    boolean checkAvailability(int floorNumber, VehicleType vehicleType);

    List<SlotAvailabilityResponse> getAllAvailability();

    int getTotalFloors();

    void addFloor(int twoWheelerSlots, int fourWheelerSlots) throws ParkingException;
}
