public class Main {

    public static void main(String[] args) {

        // Сценарій 1: нормальний життєвий цикл заявки
        System.out.println("Scenario 1: Normal application lifecycle");

        Application application1 = new Application();

        System.out.println("Current status: " +
                application1.getStatus());

        application1.submit();

        System.out.println("Current status: " +
                application1.getStatus());

        application1.review();

        System.out.println("Current status: " +
                application1.getStatus());


        // Сценарій 2: спроба розглянути заявку до подання
        System.out.println("\nScenario 2: Review before submission");

        Application application2 = new Application();

        try {
            application2.review();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }


        // Сценарій 3: повторне подання заявки
        System.out.println("\nScenario 3: Submit application twice");

        Application application3 = new Application();

        application3.submit();

        try {
            application3.submit();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}