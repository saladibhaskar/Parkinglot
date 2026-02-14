package dto;

import model.VehicleType;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class TicketResponse {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private String ticketId;
    private int slotId;
    private int floorNumber;
    private String vehicleNumber;
    private VehicleType vehicleType;
    private long entryTime;
    private long exitTime;
    private long parkingDuration;

    public TicketResponse(String ticketId, int slotId, int floorNumber, String vehicleNumber, 
                          VehicleType vehicleType, long entryTime, long exitTime, long parkingDuration) {
        this.ticketId = ticketId;
        this.slotId = slotId;
        this.floorNumber = floorNumber;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.parkingDuration = parkingDuration;
    }

    public String getTicketId() {
        return ticketId;
    }

    public int getSlotId() {
        return slotId;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public long getExitTime() {
        return exitTime;
    }

    public long getParkingDuration() {
        return parkingDuration;
    }

    private String formatDate(long epochMillis) {
        LocalDateTime dateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMillis), ZoneId.systemDefault());
        return dateTime.format(DATE_FORMATTER);
    }

    private String formatDuration(long durationMillis) {
        long totalSeconds = durationMillis / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return String.format("%02d Hours:%02d Minutes:%02d Seconds", hours, minutes, seconds);
    }

    public String formatForDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("Ticket id: ").append(ticketId).append("\n");
        sb.append("Floor: ").append(floorNumber).append("\n");
        sb.append("Slot id: ").append(slotId).append("\n");
        sb.append("Number plate: ").append(vehicleNumber).append("\n");
        sb.append("Vehicle type: ").append(vehicleType).append("\n");
        sb.append("Entry time: ").append(formatDate(entryTime));
        if (exitTime > 0) {
            sb.append("\nExit time: ").append(formatDate(exitTime));
            sb.append("\nParking duration: ").append(formatDuration(parkingDuration));
        }
        return sb.toString();
    }
}
