package shop.checkout;

import shop.order.Order;

public final class NotificationService {
    public void notifyShipped(Order order) {
        System.out.printf("[Notification] Shipment notice sent for order #%d.%n", order.getId());
    }
}
