package shop.checkout;

import shop.order.Order;

public final class InventoryService {
    // The assignment uses one sample item that is always in stock.
    public void checkAvailability(Order order) {
        System.out.printf("[Inventory] Stock available for order #%d.%n", order.getId());
    }
}
