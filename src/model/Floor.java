package model;

import java.util.*;

public class Floor {
    private int floorNumber;
    private int twoWheelerSlots;
    private int fourWheelerSlots;
    private List<Slot> slots;

    public Floor(int floorNumber, int twoWheelerSlots, int fourWheelerSlots) {
        this.floorNumber = floorNumber;
        this.twoWheelerSlots = twoWheelerSlots;
        this.fourWheelerSlots = fourWheelerSlots;
        this.slots = new ArrayList<>();
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public int getTwoWheelerSlots() {
        return twoWheelerSlots;
    }

    public int getFourWheelerSlots() {
        return fourWheelerSlots;
    }

    public List<Slot> getSlots() {
        return slots;
    }

    public void addSlot(Slot slot) {
        slots.add(slot);
    }

    public int getTotalSlots() {
        return twoWheelerSlots + fourWheelerSlots;
    }

    @Override
    public String toString() {
        return "Floor " + floorNumber + ": " + twoWheelerSlots + " two-wheeler slots, " + 
               fourWheelerSlots + " four-wheeler slots";
    }
}
