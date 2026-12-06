
public class ExpressShipping implements ShippingStrategy {

    @Override
    public double calculate(double weight) {
        return weight * 12 + 20;
    }
}
