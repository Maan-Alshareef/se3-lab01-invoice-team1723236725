package shop.payment;

public interface PaymentStrategy {
    String name();
    void pay(double amount);
}
