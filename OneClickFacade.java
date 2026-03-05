// The Facade that exposes a single method to perform the whole one-click purchase flow.
public class OneClickFacade {
    private final Inventory inventory;
    private final PaymentProcessor paymentProcessor;
    private final ShippingService shippingService;
    private final NotificationService notificationService;

    public OneClickFacade(Inventory inventory,
                          PaymentProcessor paymentProcessor,
                          ShippingService shippingService,
                          NotificationService notificationService) {
        this.inventory = inventory;
        this.paymentProcessor = paymentProcessor;
        this.shippingService = shippingService;
        this.notificationService = notificationService;
    }

    // Performs the one-click purchase. Handles orchestration and basic rollback on failure.
    public PurchaseResult purchase(Order order) {
        String item = order.getItemId();
        int qty = order.getQuantity();
        String user = order.getUserId();
        double amount = order.getPrice();

        // 1) Check and reserve inventory
        try {
            if (!inventory.checkStock(item, qty)) {
                return new PurchaseResult(false, "Item out of stock", null);
            }
            inventory.reserve(item, qty);
        } catch (OutOfStockException e) {
            return new PurchaseResult(false, "OutOfStock: " + e.getMessage(), null);
        }

        // 2) Charge payment
        try {
            paymentProcessor.charge(user, amount);
        } catch (PaymentException e) {
            // rollback inventory reservation
            inventory.release(item, qty);
            return new PurchaseResult(false, "Payment failed: " + e.getMessage(), null);
        } catch (RuntimeException e) {
            inventory.release(item, qty);
            return new PurchaseResult(false, "Unexpected payment error: " + e.getMessage(), null);
        }

        // 3) Create shipment
        String trackingId;
        try {
            trackingId = shippingService.createShipment(order);
        } catch (RuntimeException e) {
            // In a real system, you might refund and release inventory. We'll release inventory.
            inventory.release(item, qty);
            return new PurchaseResult(false, "Shipping failed: " + e.getMessage(), null);
        }

        // 4) Notify user
        try {
            notificationService.sendConfirmation(user, order, trackingId);
        } catch (RuntimeException e) {
            // Notification failure shouldn't generally fail the order. Log and continue.
            System.err.println("Warning: notification failed: " + e.getMessage());
        }

        // Success
        return new PurchaseResult(true, "Order placed successfully", trackingId);
    }
}