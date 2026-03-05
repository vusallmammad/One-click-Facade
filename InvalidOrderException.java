// Thrown for invalid order input (bad IDs, negative quantity/price, etc.)
public class InvalidOrderException extends PurchaseException {
    public InvalidOrderException() {
        super();
    }

    public InvalidOrderException(String message) {
        super(message);
    }

    public InvalidOrderException(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidOrderException(Throwable cause) {
        super(cause);
    }
}