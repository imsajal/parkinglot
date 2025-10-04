class Floor {
int number;
Map<Integer, Slot> slots; // slotNumber -> slot
}

class Slot {
int number;
SlotType slotType;
Status status;
}

enum SlotType { CAR, BIKE, TRUCK }
enum Status { FREE, OCCUPIED }

class Ticket {
int id;
String vehicleNumber;
LocalDateTime entryTime;
int floorNumber;
int slotNumber;
}

// ====== Strategy ======

interface SlotAllocationStrategy {
Slot findFreeSlot(List<Floor> floors, SlotType slotType);
}

class NearestSlotAllocationStrategy implements SlotAllocationStrategy {
public Slot findFreeSlot(List<Floor> floors, SlotType type) {
// iterate floor→spot
}
}

// ====== Services ======

interface TicketService {
Ticket generateTicket(String vehicle, Slot slot);
Ticket getTicket(int ticketId);
}

class ParkingEngine {
List<Floor> floors;
SlotAllocationStrategy slotAllocationStrategy;
TicketService ticketService;

    Ticket parkVehicle(String vehicleNumber, SlotType slotType);
    void unparkVehicle(Ticket ticket);
}