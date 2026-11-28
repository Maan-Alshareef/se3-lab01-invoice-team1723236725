package shop.checkout;

import shop.order.Order;

public final class CheckoutFacade {
    private final InventoryService inventory = new InventoryService();
    private final ShippingService shipping = new ShippingService();
    private final NotificationService notifications = new NotificationService();

    public void placeOrder(Order order) {
        inventory.checkAvailability(order);
        order.pay();
        shipping.ship(order);
        notifications.notifyShipped(order);
    }
}
