import java.util.ArrayList;
import java.util.List;

public class OrderStatusPublisher {

    private final List<OrderStatusObserver> observers =
            new ArrayList<>();

    public void addObserver(OrderStatusObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderStatusObserver observer) {
        observers.remove(observer);
    }

    public void changeStatus(String orderId, String status) {
        System.out.println(orderId + " -> " + status);

        for (OrderStatusObserver observer :
                new ArrayList<>(observers)) {
            observer.update(orderId, status);
        }
    }
}