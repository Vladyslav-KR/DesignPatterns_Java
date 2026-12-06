public class OrderValidator {

    public boolean validate(String orderId) {

        if (orderId == null || orderId.trim().isEmpty()) {
            System.out.println("Invalid order ID");
            return false;
        }

        System.out.println("Order " + orderId + " is valid");
        return true;
    }
}