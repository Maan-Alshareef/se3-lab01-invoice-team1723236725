package shop.order;

final class ShippedState extends BaseOrderState {
    ShippedState(Order order) {
        super(order, "Shipped");
    }

    @Override
    public void deliver() {
        order.changeState(new DeliveredState(order));
    }
}
