package shop.order;

import shop.payment.PaymentStrategy;

/** Concrete states override only the actions they permit. */
abstract class BaseOrderState implements OrderState {
    protected final Order order;
    private final String name;

    BaseOrderState(Order order, String name) {
        this.order = order;
        this.name = name;
    }

    @Override
    public String name() {
        return name;
    }

    private IllegalStateException denied(String action) {
        return new IllegalStateException("Cannot " + action + " order #" + order.getId()
                + " while it is " + name + ".");
    }

    @Override
    public void selectPayment(PaymentStrategy strategy) {
        throw denied("change the payment method for");
    }

    @Override
    public void pay() {
        throw denied("pay for");
    }

    @Override
    public void ship() {
        throw denied("ship");
    }

    @Override
    public void deliver() {
        throw denied("deliver");
    }

    @Override
    public void cancel() {
        throw denied("cancel");
    }
}
