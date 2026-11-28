package shop.order;

final class CancelledState extends BaseOrderState {
    CancelledState(Order order) {
        super(order, "Cancelled");
    }
}
