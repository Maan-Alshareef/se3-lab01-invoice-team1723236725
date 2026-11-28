package shop.order;

import shop.payment.PaymentStrategy;

public interface OrderState {
    String name();
    void selectPayment(PaymentStrategy strategy);
    void pay();
    void ship();
    void deliver();
    void cancel();
}
