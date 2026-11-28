package shop.order;

final class PaidState extends BaseOrderState {
    PaidState(Order order) {
        super(order, "Paid");
    }

    @Override
    public void ship() {
        order.changeState(new ShippedState(order));
    }

    @Override
    public void cancel() {
        order.changeState(new CancelledState(order));
    }
}
