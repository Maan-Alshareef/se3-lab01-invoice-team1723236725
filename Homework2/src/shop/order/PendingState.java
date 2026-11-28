package shop.order;

import shop.payment.PaymentStrategy;

final class PendingState extends BaseOrderState {
    PendingState(Order order) {
        super(order, "Pending");
    }

    @Override
    public void selectPayment(PaymentStrategy strategy) {
        order.selectPayment(strategy);
    }

    @Override
    public void pay() {
        order.processPayment();
        order.changeState(new PaidState(order));
    }

    @Override
    public void cancel() {
        order.changeState(new CancelledState(order));
    }
}
