package java.strategy.feecalculatorStrategyimpl;

import java.model.Ticket;
import java.strategy.FeeCalculatorStrategy;

import java.time.Duration;
import java.time.LocalDateTime;

public class FourWheelerFeeCalculatorStrategy implements FeeCalculatorStrategy {
    private final int basePrice  = 50;
    @Override
    public int calculateFee(Ticket ticket) {
        Duration duration = Duration.between(ticket.getEntryTime(), LocalDateTime.now());
        long minutes = duration.toMinutes();
        return basePrice + (int) (minutes * 0.5);
    }

}
