package shop.service;

import java.util.HashMap;
import java.util.Map;
import shop.order.Order;

public final class InMemoryOrderService implements OrderService {
    private final Map<Integer, Order> orders = new HashMap<>();
    private int nextId = 1;

    @Override
    public Order create(double amount) {
        Order order = new Order(nextId, amount);
        orders.put(nextId, order);
        nextId++;
        return order;
    }

    @Override
    public Order findById(int id) {
        Order order = orders.get(id);
        if (order == null) {
            throw new IllegalArgumentException("Unknown order #" + id + ".");
        }
        return order;
    }
}
