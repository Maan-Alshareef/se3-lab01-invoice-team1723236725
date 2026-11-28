package shop.payment;

import shop.external.ExternalPayPalLib;

public final class PayPalAdapter implements PaymentStrategy {
    private final ExternalPayPalLib library;

    public PayPalAdapter(ExternalPayPalLib library) {
        this.library = library;
    }

    @Override
    public String name() {
        return "PayPal";
    }

    @Override
    public void pay(double amount) {
        library.makeTransaction(amount, "USD");
    }
}
