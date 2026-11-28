package shop.payment;

import java.util.Objects;

public final class PaymentContext {
    private PaymentStrategy strategy;

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    public void pay(double amount) {
        if (strategy == null) {
            throw new IllegalStateException("Choose a payment method first (option 2).");
        }
        strategy.pay(amount);
    }
}
