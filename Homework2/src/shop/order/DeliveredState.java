package shop.order;

final class DeliveredState extends BaseOrderState {
    DeliveredState(Order order) {
        super(order, "Delivered");
    }
}
