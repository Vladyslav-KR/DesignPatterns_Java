public class NotificationHandler implements OrderStatusObserver {

    @Override
    public void update(String orderId, String status) {
        System.out.println(
                "Notification: customer informed about " +
                orderId + " status: " + status
        );
    }
}