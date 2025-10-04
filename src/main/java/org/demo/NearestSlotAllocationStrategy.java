package org.demo;

import java.util.List;
import java.util.stream.Collectors;

public class NearestSlotAllocationStrategy implements SlotAllocationStrategy{
    @Override
    public Slot findFreeSlot(List<Floor> floors, SlotType slotType) {
        for (Floor floor : floors) {
            for (Slot slot : floor.slots) {
                if (slot.status.equals(Status.FREE) && slotType.equals(slot.slotType)) {
                    return slot;
                }
            }
        }
        return null;
    }
}
