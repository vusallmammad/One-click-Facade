// Result returned by the facade after attempting a purchase
public class PurchaseResult {
    private final boolean success;
    private final String message;
    private final String trackingId;

    public PurchaseResult(boolean success, String message, String trackingId) {
        this.success = success;
        this.message = message;
        this.trackingId = trackingId;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getTrackingId() {
        return trackingId;
    }

    @Override
    public String toString() {
        return "PurchaseResult{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", trackingId='" + trackingId + '\'' +
                '}';
    }
}