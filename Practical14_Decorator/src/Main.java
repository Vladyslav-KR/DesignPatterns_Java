public class Main {

    public static void main(String[] args) {

        // Сценарій 1: базове повідомлення
        System.out.println("Scenario 1: Basic notification");

        Notifier basicNotifier = new BasicNotifier();

        basicNotifier.send("Application started");


        // Сценарій 2: повідомлення з префіксом
        System.out.println("\nScenario 2: Notification with prefix");

        Notifier prefixNotifier =
                new PrefixDecorator(
                        new BasicNotifier(),
                        "[IMPORTANT] "
                );

        prefixNotifier.send("Server requires attention");


        // Сценарій 3: комбінування декораторів
        System.out.println("\nScenario 3: Combined decorators");

        Notifier combinedNotifier =
                new TimestampDecorator(
                        new PrefixDecorator(
                                new BasicNotifier(),
                                "[INFO] "
                        )
                );

        combinedNotifier.send("System check completed");
    }
}