package shop.service;

import shop.order.Order;

public final class LoggingOrderService extends OrderServiceDecorator {
    public LoggingOrderService(OrderService wrapped) {
        super(wrapped);
    }

    @Override
    public Order create(double amount) {
        Order order = super.create(amount);
        System.out.printf("[Log] Created order #%d.%n", order.getId());
        return order;
    }

    @Override
    public Order findById(int id) {
        System.out.printf("[Log] Looking up order #%d.%n", id);
        return super.findById(id);
    }
}
