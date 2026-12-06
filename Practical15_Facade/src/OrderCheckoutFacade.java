public class OrderCheckoutFacade {

    private final OrderValidator validator;
    private final OrderProcessor processor;
    private final ReceiptPrinter printer;

    public OrderCheckoutFacade() {
        this.validator = new OrderValidator();
        this.processor = new OrderProcessor();
        this.printer = new ReceiptPrinter();
    }

    public boolean checkout(String orderId) {

        System.out.println("Starting checkout...");

        if (!validator.validate(orderId)) {
            System.out.println("Checkout cancelled.");
            return false;
        }

        processor.process(orderId);
        printer.print(orderId);

        System.out.println("Checkout completed.");
        return true;
    }
}