package ui;

import controller.ParkingController;
import dto.TicketResponse;
import dto.SlotAvailabilityResponse;
import exception.ParkingException;
import model.VehicleType;
import java.util.*;

public class ParkingUI {
    private ParkingController controller;
    private Scanner scanner;

    public ParkingUI() {
        this.controller = new ParkingController();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        initializeParking();
        showMainMenu();
    }

    private Integer readInt(String prompt, boolean allowMainMenuReturn) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();

            if (allowMainMenuReturn && (input.equalsIgnoreCase("m") || input.equalsIgnoreCase("menu"))) {
                return null;
            }

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                if (allowMainMenuReturn) {
                    System.out.println("Invalid input. Enter a number or type 'M' to return to main menu.");
                } else {
                    System.out.println("Invalid input. Enter a valid number.");
                }
            }
        }
    }

    private String readString(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private void initializeParking() {
        System.out.println("========== PARKING SYSTEM SETUP ==========");
        Integer numFloors = readInt("Enter number of floors:", false);

        int[] twoWheelerSlots = new int[numFloors];
        int[] fourWheelerSlots = new int[numFloors];

        for (int i = 0; i < numFloors; i++) {
            Integer twoCount = readInt("\nFloor " + (i + 1) + " - Enter number of two wheeler slots:", false);
            Integer fourCount = readInt("Floor " + (i + 1) + " - Enter number of four wheeler slots:", false);
            twoWheelerSlots[i] = twoCount;
            fourWheelerSlots[i] = fourCount;
        }

        controller.initializeParking(numFloors, twoWheelerSlots, fourWheelerSlots);
        System.out.println("\n✓ Multi-level parking initialized with " + numFloors + " floors");
    }

    private void showMainMenu() {
        while (true) {
            System.out.println("\n========== PARKING MANAGEMENT SYSTEM ==========");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Unpark Vehicle");
            System.out.println("3. View Available Slots");
            System.out.println("4. Add a Floor");
            System.out.println("5. Exit");
            Integer choice = readInt("Enter your choice:", false);

            switch (choice) {
                case 1:
                    handleParkVehicle();
                    break;
                case 2:
                    handleUnparkVehicle();
                    break;
                case 3:
                    handleViewAvailability();
                    break;
                case 4:
                    handleAddFloor();
                    break;
                case 5:
                    System.out.println("Thank you for using the parking system!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void handleParkVehicle() {
        try {
            // Get vehicle type
            Integer vType = readInt("\nEnter vehicle type (2 for two wheeler, 4 for four wheeler). Type 'M' for main menu:", true);
            if (vType == null) {
                return;
            }
            while (vType != 2 && vType != 4) {
                vType = readInt("Invalid vehicle type. Enter 2 for two wheeler or 4 for four wheeler. Type 'M' for main menu:", true);
                if (vType == null) {
                    return;
                }
            }

            VehicleType vehicleType = vType == 2 ? VehicleType.TWO_WHEELER : VehicleType.FOUR_WHEELER;

            // Get floor number with availability check
            int floorNum;
            while (true) {
                Integer floorInput = readInt("Enter floor number (1-" + controller.getTotalFloors() + "). Type 'M' for main menu:", true);
                if (floorInput == null) {
                    return;
                }
                floorNum = floorInput;

                if (controller.checkAvailability(floorNum, vehicleType)) {
                    break;
                }
                System.out.println("No available slots on that floor. Please try another floor.");
            }

            // Get vehicle number
            String vehicleNumber = readString("Enter vehicle number:");

            // Park the vehicle
            TicketResponse ticket = controller.parkVehicle(floorNum, vehicleType, vehicleNumber);

            System.out.println("\n✓ Parked successfully!");
            System.out.println("─────────────────────────────────────");
            System.out.println(ticket.formatForDisplay());
            System.out.println("─────────────────────────────────────");

        } catch (ParkingException e) {
            System.out.println("\n✗ Parking failed: " + e.getMessage());
        }
    }

    private void handleUnparkVehicle() {
        try {
            String ticketId = readString("\nEnter ticket id (format: F<floor>-<number>):");

            TicketResponse ticket = controller.unparkVehicle(ticketId);

            System.out.println("\n✓ Unparked successfully!");
            System.out.println("─────────────────────────────────────");
            System.out.println(ticket.formatForDisplay());
            System.out.println("─────────────────────────────────────");

        } catch (ParkingException e) {
            System.out.println("\n✗ Unpark failed: " + e.getMessage());
        }
    }

    private void handleViewAvailability() {
        List<SlotAvailabilityResponse> availability = controller.getAllAvailability();

        System.out.println("\n========== AVAILABLE SLOTS ===========");
        for (SlotAvailabilityResponse response : availability) {
            System.out.println(response.formatForDisplay());
            System.out.println();
        }
        System.out.println("======================================");
    }

    private void handleAddFloor() {
        try {
            int newFloorNumber = controller.getTotalFloors() + 1;
            System.out.println("\n========== ADD NEW FLOOR ==========");
            System.out.println("Adding Floor " + newFloorNumber);

            Integer twoWheelerSlots = readInt("Enter number of two wheeler slots for this floor (type 'M' for main menu):", true);
            if (twoWheelerSlots == null) {
                return;
            }

            Integer fourWheelerSlots = readInt("Enter number of four wheeler slots for this floor (type 'M' for main menu):", true);
            if (fourWheelerSlots == null) {
                return;
            }

            controller.addFloor(twoWheelerSlots, fourWheelerSlots);

            System.out.println("\n✓ Floor " + newFloorNumber + " added successfully!");
            System.out.println("─────────────────────────────────────");
            System.out.println("Two wheeler slots: " + twoWheelerSlots);
            System.out.println("Four wheeler slots: " + fourWheelerSlots);
            System.out.println("Total parking floors: " + controller.getTotalFloors());
            System.out.println("─────────────────────────────────────");

        } catch (ParkingException e) {
            System.out.println("\n✗ Failed to add floor: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ParkingUI ui = new ParkingUI();
        ui.start();
    }
}
