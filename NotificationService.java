// Notification subsystem: sends confirmation to user
public class NotificationService {
    public void sendConfirmation(String userId, Order order, String trackingId) {
        // In a real system, send email/SMS/push.
        // Here we print to stdout to simulate notification.
        System.out.println("Notification: user=" + userId + " your order " + order.getOrderId() +
                " was placed. Tracking: " + trackingId);
    }
}