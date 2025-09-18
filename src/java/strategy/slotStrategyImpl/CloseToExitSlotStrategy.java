package java.strategy.slotStrategyImpl;

import java.model.Floor;
import java.model.Slot;
import java.model.Vehicle;
import java.strategy.FreeSlotStrategy;

import java.util.List;

public class CloseToExitSlotStrategy implements FreeSlotStrategy {
    @Override
    public Slot getFreeSlot(Vehicle vehicle, List<Floor> floorList) {
        return null;
    }
}
