public class AuditHandler implements OrderStatusObserver {

    @Override
    public void update(String orderId, String status) {
        System.out.println(
                "Audit: recorded " + orderId + " status: " + status
        );
    }
}