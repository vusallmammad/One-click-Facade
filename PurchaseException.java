// General base exception for purchase-related errors
public class PurchaseException extends Exception {
    public PurchaseException() {
        super();
    }

    public PurchaseException(String message) {
        super(message);
    }

    public PurchaseException(String message, Throwable cause) {
        super(message, cause);
    }

    public PurchaseException(Throwable cause) {
        super(cause);
    }
}