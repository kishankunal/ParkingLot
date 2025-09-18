package java.factory;

import java.model.PaymentMode;
import java.strategy.PaymentStrategy;
import java.strategy.paymentstrategyimpl.*;

public class PaymentFactory {

    public static PaymentStrategy getPaymentStrategy(PaymentMode mode){
        return switch (mode) {
            case UPI -> new UPIPaymentStrategy();
            case CASH -> new CashPaymentStrategy();
            case CARDS -> new CardPaymentStrategy();
            case BITCOIN -> new BitcoinPaymentStrategy();
            case PASS_CREDITS -> new PassPaymentStrategy();
        };
    }
}
