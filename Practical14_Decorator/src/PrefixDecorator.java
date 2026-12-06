public class PrefixDecorator extends NotifierDecorator {

    private final String prefix;

    public PrefixDecorator(Notifier notifier, String prefix) {
        super(notifier);
        this.prefix = prefix;
    }

    @Override
    public void send(String message) {
        notifier.send(prefix + message);
    }
}