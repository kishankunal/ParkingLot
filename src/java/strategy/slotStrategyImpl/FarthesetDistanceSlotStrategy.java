package java.strategy.slotStrategyImpl;

import java.model.Floor;
import java.model.Slot;
import java.model.SlotStatus;
import java.model.Vehicle;
import java.strategy.FreeSlotStrategy;

import java.util.List;

public class FarthesetDistanceSlotStrategy implements FreeSlotStrategy {
    private static FarthesetDistanceSlotStrategy farthesetDistanceSlotStrategy;
    private FarthesetDistanceSlotStrategy() {
    }

    @Override
    public Slot getFreeSlot(Vehicle vehicle, List<Floor> floorList) {
        int n = floorList.size();
        for(int i = n-1; i>=0; i--){
            Floor floor = floorList.get(i);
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

    public static FarthesetDistanceSlotStrategy getInstance(){
        if (farthesetDistanceSlotStrategy == null) {
            farthesetDistanceSlotStrategy = new FarthesetDistanceSlotStrategy();
        }
        return farthesetDistanceSlotStrategy;
    }
}
