public interface OrderStatusObserver {
    void update(String orderId, String status);
}