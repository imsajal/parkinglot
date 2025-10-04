package org.demo;

import java.util.List;

public class ParkingEngine {
    List<Floor> floors;
    SlotAllocationStrategy slotAllocationStrategy;
    TicketService ticketService;

    public ParkingEngine(List<Floor> floors, SlotAllocationStrategy slotAllocationStrategy, TicketService ticketService) {
        this.floors = floors;
        this.slotAllocationStrategy = slotAllocationStrategy;
        this.ticketService = ticketService;
    }

    Ticket parkVehicle(String vehicleNumber, SlotType slotType) {
        Slot slot = slotAllocationStrategy.findFreeSlot(floors, slotType);
        if(slot != null) {
            slot.occupy();
            return ticketService.generateTicket(vehicleNumber, slot);
        }
        else{
            System.out.println(" No free slot!");
        }
        return null;
    }

    void unparkVehicle(Ticket ticket) {
      floors.get(ticket.floorNumber - 1).slots.get(ticket.slotNumber - 1).free();
    }

    void displayFreeSlots() {
        for (Floor floor : floors) {
            for (Slot slot : floor.slots) {
                if (slot.status.equals(Status.FREE)) {
                    System.out.println("Floor " + floor.number + " slot free " + slot.number);
                }
            }
        }
    }
}
