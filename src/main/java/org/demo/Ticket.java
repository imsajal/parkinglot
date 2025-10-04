package org.demo;

import java.time.LocalDateTime;

public class Ticket {
    int id;
    String vehicleNumber;
    LocalDateTime entryTime;
    int floorNumber;
    int slotNumber;

    public Ticket(String vehicleNumber, LocalDateTime entryTime, int floorNumber, int slotNumber) {
        this.id = (int) (Math.random() * 100);
        this.vehicleNumber = vehicleNumber;
        this.entryTime = entryTime;
        this.floorNumber = floorNumber;
        this.slotNumber = slotNumber;
    }
}
