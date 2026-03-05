import java.util.HashMap;
import java.util.Map;

// Inventory subsystem: very small in-memory simulation
public class Inventory {
    private final Map<String, Integer> stock = new HashMap<>();

    public Inventory() {
        // Seed with some items
        stock.put("item-101", 5);
        stock.put("item-102", 2);
        stock.put("item-103", 0);
    }

    // Check whether requested quantity is available
    public synchronized boolean checkStock(String itemId, int quantity) {
        return stock.getOrDefault(itemId, 0) >= quantity;
    }

    // Reserve items (reduce stock). Throws if insufficient.
    public synchronized void reserve(String itemId, int quantity) throws OutOfStockException {
        int available = stock.getOrDefault(itemId, 0);
        if (available < quantity) {
            throw new OutOfStockException("Not enough stock for item " + itemId + ": requested " + quantity + ", available " + available);
        }
        stock.put(itemId, available - quantity);
    }

    // Release reserved items (used on rollback)
    public synchronized void release(String itemId, int quantity) {
        int available = stock.getOrDefault(itemId, 0);
        stock.put(itemId, available + quantity);
    }

    // For debugging
    public synchronized int getAvailable(String itemId) {
        return stock.getOrDefault(itemId, 0);
    }
}