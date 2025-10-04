package org.demo;

public class Slot {
    int number;
    int floorNumber;
    SlotType slotType;
    Status status;

    public Slot(int number, int floorNumber, SlotType slotType) {
        this.number = number;
        this.floorNumber = floorNumber;
        this.slotType = slotType;
        this.status = Status.FREE;
    }

    void occupy() { this.status = Status.OCCUPIED; }
    void free() { this.status = Status.FREE; }
}
