public class Task implements TaskNode {

    private final String title;
    private final int hours;

    public Task(String title, int hours) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Task title cannot be empty"
            );
        }

        if (hours < 0) {
            throw new IllegalArgumentException(
                    "Hours cannot be negative"
            );
        }

        this.title = title;
        this.hours = hours;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public int totalHours() {
        return hours;
    }

    @Override
    public void print(String indent) {
        System.out.println(
                indent + "- " + title + " (" + hours + " hours)"
        );
    }
}