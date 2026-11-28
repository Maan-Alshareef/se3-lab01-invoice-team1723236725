package shop.payment;

import java.util.Locale;

public final class CashOnDelivery implements PaymentStrategy {
    @Override
    public String name() {
        return "Cash on delivery";
    }

    @Override
    public void pay(double amount) {
        System.out.printf(Locale.ROOT,
                "[Cash on delivery] Confirmed. Collect %.2f USD on delivery.%n", amount);
    }
}
