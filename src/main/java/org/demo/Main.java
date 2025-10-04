package org.demo;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {


        Slot truckSlotFloor1 = new Slot(1, 1, SlotType.TRUCK);
        Slot carSlotFloor1 = new Slot(2, 1, SlotType.CAR);
        Slot bikeSlotFloor1 = new Slot(3, 1, SlotType.BIKE);

        Slot truckSlotFloor2 = new Slot(4, 2, SlotType.TRUCK);
        Slot carSlotFloor2 = new Slot(5, 2, SlotType.CAR);
        Slot bikeSlotFloor2 = new Slot(6, 2, SlotType.BIKE);

        Slot truckSlotFloor3 = new Slot(7, 3, SlotType.TRUCK);
        Slot carSlotFloor3 = new Slot(8, 3, SlotType.CAR);
        Slot bikeSlotFloor3 = new Slot(9, 3, SlotType.BIKE);

        List<Slot> floor1Slots = new ArrayList<>();
        floor1Slots.add(truckSlotFloor1);
        floor1Slots.add(carSlotFloor1);
        floor1Slots.add(bikeSlotFloor1);

        List<Slot> floor2Slots = new ArrayList<>();
        floor2Slots.add(truckSlotFloor2);
        floor2Slots.add(carSlotFloor2);
        floor2Slots.add(bikeSlotFloor2);

        List<Slot> floor3Slots = new ArrayList<>();
        floor3Slots.add(truckSlotFloor3);
        floor3Slots.add(carSlotFloor3);
        floor3Slots.add(bikeSlotFloor3);

        Floor floor1 = new Floor(1, floor1Slots);
        Floor floor2 = new Floor(2, floor2Slots);
        Floor floor3 = new Floor(3, floor3Slots);

        List<Floor> floorList = new ArrayList<>();
        floorList.add(floor1);
        floorList.add(floor2);
        floorList.add(floor3);

        SlotAllocationStrategy slotAllocationStrategy = new NearestSlotAllocationStrategy();

        ParkingEngine parkingEngine = new ParkingEngine(floorList, slotAllocationStrategy, new TicketServiceImpl());

        Ticket t1 = parkingEngine.parkVehicle("v1", SlotType.CAR);
        System.out.println( "floor " + t1.floorNumber + " " + "slot " + t1.slotNumber);
        Ticket t2 = parkingEngine.parkVehicle("v2", SlotType.CAR);
        System.out.println( "floor " + t2.floorNumber + " " + "slot " + t2.slotNumber);
        parkingEngine.unparkVehicle(t1);
        Ticket t3 = parkingEngine.parkVehicle("v3", SlotType.CAR);
        System.out.println( "floor " + t3.floorNumber + " " + "slot " + t3.slotNumber);
        System.out.println();
        parkingEngine.displayFreeSlots();

        // improvements
        // add map for slots
        // add private to all fileds and expose getter and setter
    }
}