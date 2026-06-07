import java.util.List;
import java.util.Arrays;

// ==========================================
// Domain Object (Simple Data Holder)
// ==========================================
class Order {
    private String orderId;
    private String orderType; // "PHYSICAL" or "DIGITAL"
    private double amount;

    public Order(String orderId, String orderType, double amount) {
        this.orderId = orderId;
        this.orderType = orderType;
        this.amount = amount;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getOrderType() {
        return orderType;
    }

    public double getAmount() {
        return amount;
    }
}

// ==========================================
// 1. STRATEGY PATTERN: Payment Processing
// ==========================================
interface PaymentStrategy {
    boolean pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.printf("[Strategy] Processing $%.2f via Credit Card.\n", amount);
        return true;
    }
}

class PayPalPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.printf("[Strategy] Processing $%.2f via PayPal.\n", amount);
        return true;
    }
}

// ==========================================
// 2. DECORATOR PATTERN: Notification System
// ==========================================
interface Notifier {
    void send(String message);
}

class EmailNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("[Decorator Base] Sending Email: " + message);
    }
}

abstract class NotifierDecorator implements Notifier {
    protected Notifier wrapper;

    public NotifierDecorator(Notifier wrapper) {
        this.wrapper = wrapper;
    }

    @Override
    public void send(String message) {
        wrapper.send(message);
    }
}

class SMSNotifierDecorator extends NotifierDecorator {
    public SMSNotifierDecorator(Notifier wrapper) {
        super(wrapper);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("[Decorator Extension] Sending SMS: " + message);
    }
}

class SlackNotifierDecorator extends NotifierDecorator {
    public SlackNotifierDecorator(Notifier wrapper) {
        super(wrapper);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("[Decorator Extension] Sending Slack ping: " + message);
    }
}

// ==========================================
// 3. TEMPLATE METHOD PATTERN: Order Processing
// ==========================================
abstract class OrderProcessor {
    protected PaymentStrategy paymentStrategy;
    protected Notifier notifier;

    public OrderProcessor(PaymentStrategy paymentStrategy, Notifier notifier) {
        this.paymentStrategy = paymentStrategy;
        this.notifier = notifier;
    }

    public final void processOrder(Order order) {
        System.out.println("\n--- Starting Order Processing for Order #" + order.getOrderId() + " ---");

        validateOrder(order);
        prepareItem(order);
        processPayment(order);
        sendNotifications(order);

        System.out.println("--- Order #" + order.getOrderId() + " Processing Complete ---\n");
    }

    protected abstract void validateOrder(Order order);

    protected abstract void prepareItem(Order order);

    private void processPayment(Order order) {
        boolean success = paymentStrategy.pay(order.getAmount());
        if (!success) {
            throw new RuntimeException("Payment failed!");
        }
    }

    private void sendNotifications(Order order) {
        notifier.send("Order #" + order.getOrderId() + " has been successfully processed.");
    }
}

class PhysicalOrderProcessor extends OrderProcessor {
    public PhysicalOrderProcessor(PaymentStrategy paymentStrategy, Notifier notifier) {
        super(paymentStrategy, notifier);
    }

    @Override
    protected void validateOrder(Order order) {
        System.out.println("[Template Step] Validating physical shipping address and box dimensions.");
    }

    @Override
    protected void prepareItem(Order order) {
        System.out.println("[Template Step] Reserving inventory, printing shipping label, and boxing item.");
    }
}

class DigitalOrderProcessor extends OrderProcessor {
    public DigitalOrderProcessor(PaymentStrategy paymentStrategy, Notifier notifier) {
        super(paymentStrategy, notifier);
    }

    @Override
    protected void validateOrder(Order order) {
        System.out.println("[Template Step] Validating user email address and account status.");
    }

    @Override
    protected void prepareItem(Order order) {
        System.out.println("[Template Step] Generating software license key and preparing download links.");
    }
}

// ==========================================
// 4. FACTORY PATTERN: Assembly & Instantiation
// ==========================================
class OrderProcessorFactory {
    public static OrderProcessor createProcessor(Order order, String paymentType, List<String> notifications) {
        System.out.println("[Factory] Assembling system dependencies...");

        PaymentStrategy strategy;
        if ("paypal".equalsIgnoreCase(paymentType)) {
            strategy = new PayPalPayment();
        } else {
            strategy = new CreditCardPayment();
        }

        Notifier notifier = new EmailNotifier();

        if (notifications.contains("sms")) {
            notifier = new SMSNotifierDecorator(notifier);
        }
        if (notifications.contains("slack")) {
            notifier = new SlackNotifierDecorator(notifier);
        }

        if ("PHYSICAL".equalsIgnoreCase(order.getOrderType())) {
            return new PhysicalOrderProcessor(strategy, notifier);
        } else if ("DIGITAL".equalsIgnoreCase(order.getOrderType())) {
            return new DigitalOrderProcessor(strategy, notifier);
        } else {
            throw new IllegalArgumentException("Unknown order type: " + order.getOrderType());
        }
    }
}

// ==========================================
// MAIN CLASS (Execution Demo)
// ==========================================
public class EcommercePatterns {
    public static void main(String[] args) {
        // Scenario A: Buying a physical laptop with Credit Card, wanting Email and SMS
        // updates.
        Order order1 = new Order("1001", "PHYSICAL", 1250.00);
        OrderProcessor processor1 = OrderProcessorFactory.createProcessor(
                order1,
                "cc",
                Arrays.asList("sms"));
        processor1.processOrder(order1);

        // Scenario B: Buying a digital video game with PayPal, wanting Email, SMS, and
        // Slack updates.
        Order order2 = new Order("2002", "DIGITAL", 59.99);
        OrderProcessor processor2 = OrderProcessorFactory.createProcessor(
                order2,
                "paypal",
                Arrays.asList("sms", "slack"));
        processor2.processOrder(order2);
    }
}