package java.factory;

import java.model.VehicleType;
import java.strategy.FreeSlotStrategy;
import java.strategy.slotStrategyImpl.FarthesetDistanceSlotStrategy;
import java.strategy.slotStrategyImpl.FirstEmptyFreeSlotStrategy;

public class FreeSlotFactory {
    public static FreeSlotStrategy getFreeSlotInstance(VehicleType type){
        return switch (type) {
            case TWO_WHEELER -> FirstEmptyFreeSlotStrategy.getInstance();
            case FOUR_WHEELER -> FarthesetDistanceSlotStrategy.getInstance();
        };
    }
}
