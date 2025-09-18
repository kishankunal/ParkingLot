package java.factory;

import java.model.VehicleType;
import java.strategy.FeeCalculatorStrategy;
import java.strategy.feecalculatorStrategyimpl.FourWheelerFeeCalculatorStrategy;
import java.strategy.feecalculatorStrategyimpl.TwoWheelerFeeCalculatorStrategy;

public class FeeCalculatorFactory {
    public static FeeCalculatorStrategy getFeeCalStrategy(VehicleType vehicleType){
        return switch (vehicleType) {
            case TWO_WHEELER -> new TwoWheelerFeeCalculatorStrategy();
            case FOUR_WHEELER -> new FourWheelerFeeCalculatorStrategy();
        };
    }
}
