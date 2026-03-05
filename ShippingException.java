// Thrown when shipment creation or shipping service fails
public class ShippingException extends PurchaseException {
    public ShippingException() {
        super();
    }

    public ShippingException(String message) {
        super(message);
    }

    public ShippingException(String message, Throwable cause) {
        super(message, cause);
    }

    public ShippingException(Throwable cause) {
        super(cause);
    }
}