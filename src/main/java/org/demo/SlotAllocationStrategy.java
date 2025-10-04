package org.demo;

import java.util.List;

public interface SlotAllocationStrategy {
    Slot findFreeSlot(List<Floor> floors, SlotType slotType);
}
