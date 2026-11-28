package shop.checkout;

import shop.order.Order;

public final class ShippingService {
    public void ship(Order order) {
        order.ship();
        System.out.printf("[Shipping] Dispatched order #%d.%n", order.getId());
    }
}
