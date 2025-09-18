package java.strategy;

import java.model.Invoice;

public interface PaymentStrategy {
    void pay(Invoice invoice);
}
