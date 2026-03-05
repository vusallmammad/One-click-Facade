import java.util.UUID;

// Shipping subsystem: simulates creation of shipments and returns a tracking id
public class ShippingService {
    public String createShipment(Order order) {
        // In a real system, this would call logistics APIs.
        // Here we just return a pseudo tracking id.
        return "TRACK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}