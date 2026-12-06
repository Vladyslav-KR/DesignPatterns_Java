public class AnalyticsHandler implements OrderStatusObserver {

    @Override
    public void update(String orderId, String status) {
        System.out.println(
                "Analytics: updated statistics for " +
                orderId + " status: " + status
        );
    }
}