import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimestampDecorator extends NotifierDecorator {

    public TimestampDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );

        notifier.send("[" + timestamp + "] " + message);
    }
}