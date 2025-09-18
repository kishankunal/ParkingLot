package java.strategy.slotStrategyImpl;

import java.model.Floor;
import java.model.Slot;
import java.model.SlotStatus;
import java.model.Vehicle;
import java.strategy.FreeSlotStrategy;

import java.util.List;

public class FirstEmptyFreeSlotStrategy implements FreeSlotStrategy {
    private static FirstEmptyFreeSlotStrategy firstEmptyFreeSlotStrategy;
    private FirstEmptyFreeSlotStrategy() {
    }

    @Override
    public Slot getFreeSlot(Vehicle vehicle, List<Floor> floorList) {
        for(Floor floor : floorList){
            if(floor.getFreeSlotsMap().get(vehicle.getVehicleType())>0){
                for(Slot slot : floor.getSlotsMap().get(vehicle.getVehicleType())){
                    if(slot.getStatus().equals(SlotStatus.FREE)){
                        slot.setVehicle(vehicle);
                        slot.setStatus(SlotStatus.OCCUPIED);
                        floor.getFreeSlotsMap().computeIfPresent(vehicle.getVehicleType(), (key, value) -> value - 1);
                        return slot;
                    }
                }
            }
        }
        return null; // this case will never arrive;
    }

    public static FirstEmptyFreeSlotStrategy getInstance(){
        if (firstEmptyFreeSlotStrategy == null) {
            firstEmptyFreeSlotStrategy = new FirstEmptyFreeSlotStrategy();
        }
        return firstEmptyFreeSlotStrategy;
    }
}
