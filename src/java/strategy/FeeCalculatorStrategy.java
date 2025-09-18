package java.strategy;

import java.model.Ticket;

public interface FeeCalculatorStrategy {
    int calculateFee(Ticket ticket);
}
