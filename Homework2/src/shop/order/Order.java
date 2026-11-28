package shop.order;

import java.math.BigDecimal;
import shop.payment.PaymentContext;
import shop.payment.PaymentStrategy;

public final class Order {
    private final int id;
    private final double amount;
    private final PaymentContext payment = new PaymentContext();
    private OrderState state = new PendingState(this);

    public Order(int id, double amount) {
        if (!Double.isFinite(amount) || amount <= 0
                || BigDecimal.valueOf(amount).stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Enter a positive USD amount with at most two decimal places.");
        }
        this.id = id;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return state.name();
    }

    public void setPaymentStrategy(PaymentStrategy strategy) {
        state.selectPayment(strategy);
    }

    public void pay() {
        state.pay();
    }

    public void ship() {
        state.ship();
    }

    public void deliver() {
        state.deliver();
    }

    public void cancel() {
        state.cancel();
    }

    // Internal hooks are accessible only to the order package.
    void selectPayment(PaymentStrategy strategy) {
        payment.setPaymentStrategy(strategy);
    }

    void processPayment() {
        payment.pay(amount);
    }

    void changeState(OrderState next) {
        System.out.printf("Order #%d: %s -> %s%n", id, state.name(), next.name());
        state = next;
    }
}
