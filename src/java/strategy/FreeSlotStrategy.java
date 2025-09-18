package java.strategy;

import java.model.Floor;
import java.model.Slot;
import java.model.Vehicle;

import java.util.List;

public interface FreeSlotStrategy {
    Slot getFreeSlot(Vehicle vehicle, List<Floor> floorList);
}
