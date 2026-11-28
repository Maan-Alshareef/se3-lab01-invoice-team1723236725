package shop.service;

import shop.order.Order;

public abstract class OrderServiceDecorator implements OrderService {
    protected final OrderService wrapped;

    protected OrderServiceDecorator(OrderService wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public Order create(double amount) {
        return wrapped.create(amount);
    }

    @Override
    public Order findById(int id) {
        return wrapped.findById(id);
    }
}
