// Demo of the One-Click Facade
public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        ShippingService shippingService = new ShippingService();
        NotificationService notificationService = new NotificationService();

        OneClickFacade facade = new OneClickFacade(inventory, paymentProcessor, shippingService, notificationService);

        // Example 1: successful purchase
        Order order1 = new Order("ord-001", "user-123", "item-101", 1, 49.99);
        System.out.println("Before purchase, available item-101: " + inventory.getAvailable("item-101"));
        PurchaseResult result1 = facade.purchase(order1);
        System.out.println("Result1: " + result1);
        System.out.println("After purchase, available item-101: " + inventory.getAvailable("item-101"));

        // Example 2: out of stock
        Order order2 = new Order("ord-002", "user-123", "item-103", 1, 19.99);
        PurchaseResult result2 = facade.purchase(order2);
        System.out.println("Result2: " + result2);

        // Example 3: payment failure
        Order order3 = new Order("ord-003", "bad-user", "item-102", 1, 29.99);
        System.out.println("Before purchase, available item-102: " + inventory.getAvailable("item-102"));
        PurchaseResult result3 = facade.purchase(order3);
        System.out.println("Result3: " + result3);
        System.out.println("After failed payment, available item-102: " + inventory.getAvailable("item-102"));
    }
}