public class Main {

    public static void main(String[] args) {

        OrderCheckoutFacade facade =
                new OrderCheckoutFacade();

        // Сценарій 1: коректне замовлення
        System.out.println("Scenario 1: Valid order");

        facade.checkout("ORD-1001");


        // Сценарій 2: інше коректне замовлення
        System.out.println("\nScenario 2: Another valid order");

        facade.checkout("ORD-1002");


        // Сценарій 3: некоректне замовлення
        System.out.println("\nScenario 3: Invalid order");

        facade.checkout(" ");
    }
}