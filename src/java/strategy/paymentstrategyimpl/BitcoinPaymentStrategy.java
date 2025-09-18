package java.strategy.paymentstrategyimpl;

import java.model.Invoice;
import java.model.PaymentStatus;
import java.strategy.PaymentStrategy;

public class BitcoinPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(Invoice invoice) {
        //taking as user is willing to pay
        invoice.setPaymentStatus(PaymentStatus.PAID);
        //TODO handle other cases
    }
}
