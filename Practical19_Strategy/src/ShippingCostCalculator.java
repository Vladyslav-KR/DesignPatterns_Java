
public class ShippingCostCalculator {

    private ShippingStrategy strategy;

    public ShippingCostCalculator(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(double weight) {
        if (strategy == null) {
            throw new IllegalStateException(
                    "Shipping strategy is not selected"
            );
        }

        if (weight < 0) {
            throw new IllegalArgumentException(
                    "Weight cannot be negative"
            );
        }

        return strategy.calculate(weight);
    }
}
