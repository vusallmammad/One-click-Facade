// Payment subsystem: simulates payment processing
public class PaymentProcessor {
    // Simulate a payment. Might throw PaymentException on failure.
    public void charge(String userId, double amount) throws PaymentException {
        // For simulation: fail if amount is negative or if userId equals "bad-user"
        if (amount < 0) {
            throw new PaymentException("Invalid payment amount: " + amount);
        }
        if ("bad-user".equals(userId)) {
            throw new PaymentException("Payment declined for user: " + userId);
        }
        // Simulate processing delay (omitted for brevity).
        // In real world, integrate with a payment gateway here.
    }
}