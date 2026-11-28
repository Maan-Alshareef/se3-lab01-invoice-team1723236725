package shop.service;

import shop.order.Order;

public interface OrderService {
    Order create(double amount);
    Order findById(int id);
}
