public class Main {

    public static void main(String[] args) {

        LegacyFileWriter writer = new LegacyFileWriter();

        // Сценарій 1: звичайне інформаційне повідомлення
        System.out.println("Scenario 1: INFO message");

        Logger infoLogger =
                new LegacyLoggerAdapter(writer, "INFO");

        infoLogger.log("Application started");


        // Сценарій 2: повідомлення про помилку
        System.out.println("\nScenario 2: ERROR message");

        Logger errorLogger =
                new LegacyLoggerAdapter(writer, "ERROR");

        errorLogger.log("Database connection failed");


        // Сценарій 3: попередження
        System.out.println("\nScenario 3: WARNING message");

        Logger warningLogger =
                new LegacyLoggerAdapter(writer, "WARNING");

        warningLogger.log("Low disk space");
    }
}