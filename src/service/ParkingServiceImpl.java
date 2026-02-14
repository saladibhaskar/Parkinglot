package service;

import dto.ParkingRequest;
import dto.TicketResponse;
import dto.SlotAvailabilityResponse;
import exception.*;
import model.*;
import repository.*;
import java.util.*;

public class ParkingServiceImpl implements ParkingService {
    private SlotRepository slotRepository;
    private TicketRepository ticketRepository;
    private int totalFloors;
    private Map<Integer, Integer> ticketCounterByFloor;
    private Map<Integer, Integer> slotCounterByFloor;

    public ParkingServiceImpl() {
        this.slotRepository = new SlotRepositoryImpl();
        this.ticketRepository = new TicketRepositoryImpl();
        this.ticketCounterByFloor = new HashMap<>();
        this.slotCounterByFloor = new HashMap<>();
    }

    @Override
    public void initializeParking(int totalFloors, int[] twoWheelerSlots, int[] fourWheelerSlots) {
        this.totalFloors = totalFloors;

        for (int floor = 1; floor <= totalFloors; floor++) {
            ticketCounterByFloor.put(floor, 1);
            slotCounterByFloor.put(floor, 1);
            int slotId = 1;

            // Create two wheeler slots
            for (int i = 0; i < twoWheelerSlots[floor - 1]; i++) {
                Slot slot = new Slot(slotId++, VehicleType.TWO_WHEELER, floor);
                slotRepository.addSlot(slot);
            }

            // Create four wheeler slots
            for (int i = 0; i < fourWheelerSlots[floor - 1]; i++) {
                Slot slot = new Slot(slotId++, VehicleType.FOUR_WHEELER, floor);
                slotRepository.addSlot(slot);
            }

            slotCounterByFloor.put(floor, slotId);
        }
    }

    @Override
    public void addFloor(int twoWheelerSlots, int fourWheelerSlots) throws ParkingException {
        if (twoWheelerSlots < 0 || fourWheelerSlots < 0) {
            throw new ParkingException("Invalid slot count. Slot counts must be non-negative.");
        }
        
        if (twoWheelerSlots == 0 && fourWheelerSlots == 0) {
            throw new ParkingException("Floor must have at least one slot.");
        }

        int newFloorNumber = totalFloors + 1;
        ticketCounterByFloor.put(newFloorNumber, 1);
        slotCounterByFloor.put(newFloorNumber, 1);
        int slotId = 1;

        // Create two wheeler slots for new floor
        for (int i = 0; i < twoWheelerSlots; i++) {
            Slot slot = new Slot(slotId++, VehicleType.TWO_WHEELER, newFloorNumber);
            slotRepository.addSlot(slot);
        }

        // Create four wheeler slots for new floor
        for (int i = 0; i < fourWheelerSlots; i++) {
            Slot slot = new Slot(slotId++, VehicleType.FOUR_WHEELER, newFloorNumber);
            slotRepository.addSlot(slot);
        }

        slotCounterByFloor.put(newFloorNumber, slotId);
        totalFloors++;
    }

    @Override
    public TicketResponse parkVehicle(ParkingRequest request) throws ParkingException {
        int floorNumber = request.getFloorNumber();
        VehicleType vehicleType = request.getVehicleType();
        String vehicleNumber = request.getVehicleNumber();

        // Validate floor number
        if (floorNumber < 1 || floorNumber > totalFloors) {
            throw new ParkingException("Invalid floor number: " + floorNumber);
        }

        // Check if vehicle already parked
        if (ticketRepository.isVehicleParked(vehicleNumber)) {
            throw new VehicleAlreadyParkedException("Vehicle " + vehicleNumber + " is already parked");
        }

        // Find vacant slot
        Slot slot = slotRepository.findVacantSlot(floorNumber, vehicleType);
        if (slot == null) {
            throw new SlotNotAvailableException("No available " + vehicleType + " slots on floor " + floorNumber);
        }

        // Park the vehicle
        slot.setOccupied(true);

        // Generate ticket
        int counter = ticketCounterByFloor.get(floorNumber);
        String ticketId = "F" + floorNumber + "-" + counter;
        ticketCounterByFloor.put(floorNumber, counter + 1);

        Ticket ticket = new Ticket(ticketId, slot.getSlotId(), floorNumber, vehicleType, vehicleNumber);
        ticketRepository.saveTicket(ticket);

        return convertToTicketResponse(ticket);
    }

    @Override
    public TicketResponse unparkVehicle(String ticketId) throws ParkingException {
        // Find ticket
        Ticket ticket = ticketRepository.findTicketById(ticketId);
        if (ticket == null) {
            throw new InvalidTicketException("Invalid ticket ID: " + ticketId);
        }

        // Find and free the slot
        Slot slot = slotRepository.findSlotById(ticket.getFloorNumber(), ticket.getSlotId());
        if (slot == null) {
            throw new ParkingException("Slot not found for ticket: " + ticketId);
        }

        slot.setOccupied(false);
        ticket.setExitTime(System.currentTimeMillis());

        // Remove ticket
        ticketRepository.removeTicket(ticketId);

        return convertToTicketResponse(ticket);
    }

    @Override
    public boolean checkAvailability(int floorNumber, VehicleType vehicleType) {
        if (floorNumber < 1 || floorNumber > totalFloors) {
            return false;
        }

        Slot slot = slotRepository.findVacantSlot(floorNumber, vehicleType);
        return slot != null;
    }

    @Override
    public List<SlotAvailabilityResponse> getAllAvailability() {
        List<SlotAvailabilityResponse> responses = new ArrayList<>();

        for (int floor = 1; floor <= totalFloors; floor++) {
            int twoWAvailable = slotRepository.countAvailableSlots(floor, VehicleType.TWO_WHEELER);
            int twoWTotal = slotRepository.countTotalSlots(floor, VehicleType.TWO_WHEELER);
            int fourWAvailable = slotRepository.countAvailableSlots(floor, VehicleType.FOUR_WHEELER);
            int fourWTotal = slotRepository.countTotalSlots(floor, VehicleType.FOUR_WHEELER);

            responses.add(new SlotAvailabilityResponse(floor, twoWAvailable, twoWTotal, fourWAvailable, fourWTotal));
        }

        return responses;
    }

    @Override
    public int getTotalFloors() {
        return totalFloors;
    }

    private TicketResponse convertToTicketResponse(Ticket ticket) {
        return new TicketResponse(
            ticket.getTicketId(),
            ticket.getSlotId(),
            ticket.getFloorNumber(),
            ticket.getVehicleNumber(),
            ticket.getVehicleType(),
            ticket.getEntryTime(),
            ticket.getExitTime(),
            ticket.getParkingDuration()
        );
    }
}
