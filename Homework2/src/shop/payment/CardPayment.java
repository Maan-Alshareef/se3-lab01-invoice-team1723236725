package shop.payment;

import java.util.Locale;

public final class CardPayment implements PaymentStrategy {
    @Override
    public String name() {
        return "Card";
    }

    @Override
    public void pay(double amount) {
        System.out.printf(Locale.ROOT, "[Card] Approved %.2f USD.%n", amount);
    }
}
