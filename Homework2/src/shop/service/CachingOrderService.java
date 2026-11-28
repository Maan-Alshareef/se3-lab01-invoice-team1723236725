package shop.service;

import java.util.HashMap;
import java.util.Map;
import shop.order.Order;

public final class CachingOrderService extends OrderServiceDecorator {
    private final Map<Integer, Order> cache = new HashMap<>();

    public CachingOrderService(OrderService wrapped) {
        super(wrapped);
    }

    @Override
    public Order findById(int id) {
        Order cached = cache.get(id);
        if (cached != null) {
            System.out.printf("[Cache] Hit for #%d.%n", id);
            return cached;
        }
        Order order = super.findById(id);
        cache.put(id, order);
        System.out.printf("[Cache] Miss for #%d; loaded from the service.%n", id);
        return order;
    }
}
