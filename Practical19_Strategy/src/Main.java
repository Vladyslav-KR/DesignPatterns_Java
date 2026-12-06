
public class Main {

    public static void main(String[] args) {

        double weight = 2.0;

        // Сценарій 1: стандартна доставка
        ShippingCostCalculator calculator =
                new ShippingCostCalculator(
                        new StandardShipping()
                );

        System.out.println("Scenario 1: Standard shipping");
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Cost: " +
                calculator.calculate(weight));


        // Сценарій 2: експрес-доставка
        calculator.setStrategy(new ExpressShipping());

        System.out.println("\nScenario 2: Express shipping");
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Cost: " +
                calculator.calculate(weight));


        // Сценарій 3: самовивіз
        calculator.setStrategy(new PickupShipping());

        System.out.println("\nScenario 3: Pickup");
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Cost: " +
                calculator.calculate(weight));
    }
}
