public class Main {

    public static void main(String[] args) {

        OrderStatusPublisher publisher =
                new OrderStatusPublisher();

        AuditHandler audit = new AuditHandler();
        NotificationHandler notification =
                new NotificationHandler();
        AnalyticsHandler analytics = new AnalyticsHandler();

        // Реєстрація підписників
        publisher.addObserver(audit);
        publisher.addObserver(notification);
        publisher.addObserver(analytics);

        // Сценарій 1: повідомлення всіх підписників
        System.out.println("Scenario 1: Notify all observers");
        publisher.changeStatus("ORDER-101", "Processing");

        // Сценарій 2: видалення підписника
        System.out.println("\nScenario 2: Remove notification observer");
        publisher.removeObserver(notification);
        publisher.changeStatus("ORDER-101", "Shipped");

        // Сценарій 3: повторна реєстрація підписника
        System.out.println("\nScenario 3: Add observer again");
        publisher.addObserver(notification);
        publisher.changeStatus("ORDER-101", "Delivered");
    }
}