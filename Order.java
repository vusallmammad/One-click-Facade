// Simple domain object representing an order
public class Order {
    private final String orderId;
    private final String userId;
    private final String itemId;
    private final int quantity;
    private final double price; // total price

    public Order(String orderId, String userId, String itemId, int quantity, double price) {
        this.orderId = orderId;
        this.userId = userId;
        this.itemId = itemId;
        this.quantity = quantity;
        this.price = price;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getUserId() {
        return userId;
    }

    public String getItemId() {
        return itemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", userId='" + userId + '\'' +
                ", itemId='" + itemId + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }
}