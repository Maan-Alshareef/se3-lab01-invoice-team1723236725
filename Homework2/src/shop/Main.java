package shop;

import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;
import shop.checkout.CheckoutFacade;
import shop.external.ExternalPayPalLib;
import shop.order.Order;
import shop.payment.CardPayment;
import shop.payment.CashOnDelivery;
import shop.payment.PayPalAdapter;
import shop.payment.PaymentStrategy;
import shop.service.CachingOrderService;
import shop.service.InMemoryOrderService;
import shop.service.LoggingOrderService;
import shop.service.OrderService;

public final class Main {
    private final Scanner input = new Scanner(System.in);
    private final OrderService orders =
            new LoggingOrderService(new CachingOrderService(new InMemoryOrderService()));
    private final CheckoutFacade checkout = new CheckoutFacade();
    private final Map<String, PaymentStrategy> methods = Map.of(
            "1", new CardPayment(),
            "2", new CashOnDelivery(),
            "3", new PayPalAdapter(new ExternalPayPalLib()));
    private Order current;

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        System.out.println("ORDER MANAGEMENT");
        System.out.println("1 Create order    2 Choose payment    3 Pay         4 Ship");
        System.out.println("5 Deliver         6 Cancel            7 Status      8 Exit");

        while (true) {
            try {
                String choice = read("Choice (1-8): ");
                switch (choice) {
                    case "1":
                        createOrder();
                        break;
                    case "2":
                        choosePayment(activeOrder());
                        break;
                    case "3":
                        pay(activeOrder());
                        break;
                    case "4":
                        activeOrder().ship();
                        break;
                    case "5":
                        activeOrder().deliver();
                        break;
                    case "6":
                        activeOrder().cancel();
                        break;
                    case "7":
                        Order order = orders.findById(activeOrder().getId());
                        System.out.printf(Locale.ROOT, "Order #%d | %.2f USD | %s%n",
                                order.getId(), order.getAmount(), order.getStatus());
                        break;
                    case "8":
                        System.out.println("Goodbye.");
                        return;
                    default:
                        System.out.println("Enter a menu number from 1 to 8.");
                }
            } catch (IllegalArgumentException | IllegalStateException error) {
                System.out.println("Error: " + error.getMessage());
            } catch (NoSuchElementException endOfInput) {
                return;
            }
        }
    }

    private Order activeOrder() {
        if (current == null) {
            throw new IllegalStateException("Create an order first (option 1).");
        }
        return current;
    }

    private void createOrder() {
        String value = read("Amount (USD): ");
        if (!value.matches("[0-9]+([.][0-9]{1,2})?")) {
            throw new IllegalArgumentException("Use a positive amount such as 49.95.");
        }
        current = orders.create(Double.parseDouble(value));
        System.out.printf(Locale.ROOT, "Order #%d | %.2f USD | %s%n",
                current.getId(), current.getAmount(), current.getStatus());
    }

    private void choosePayment(Order order) {
        PaymentStrategy method = methods.get(read("Method (1 Card / 2 Cash on delivery / 3 PayPal): "));
        if (method == null) {
            throw new IllegalArgumentException("Choose payment method 1, 2 or 3.");
        }
        order.setPaymentStrategy(method);
        System.out.printf("Order #%d payment method: %s%n", order.getId(), method.name());
    }

    private void pay(Order order) {
        String mode = read("Payment (1 Pay only / 2 Full checkout): ");
        switch (mode) {
            case "1":
                order.pay();
                break;
            case "2":
                checkout.placeOrder(order);
                break;
            default:
                throw new IllegalArgumentException("Choose 1 for payment or 2 for full checkout.");
        }
    }

    private String read(String prompt) {
        System.out.print(prompt);
        System.out.flush();
        return input.nextLine().trim();
    }
}
