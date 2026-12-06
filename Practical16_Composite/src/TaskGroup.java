import java.util.ArrayList;
import java.util.List;

public class TaskGroup implements TaskNode {

    private final String title;
    private final List<TaskNode> tasks = new ArrayList<>();

    public TaskGroup(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Group title cannot be empty"
            );
        }

        this.title = title;
    }

    public void add(TaskNode task) {

        if (task == null) {
            throw new IllegalArgumentException(
                    "Task cannot be null"
            );
        }

        if (task == this) {
            throw new IllegalArgumentException(
                    "A group cannot contain itself"
            );
        }

        if (task instanceof TaskGroup) {
            TaskGroup group = (TaskGroup) task;

            if (group.containsGroup(this)) {
                throw new IllegalArgumentException(
                        "Adding this group would create a cycle"
                );
            }
        }

        tasks.add(task);
    }

    private boolean containsGroup(TaskGroup target) {

        if (this == target) {
            return true;
        }

        for (TaskNode task : tasks) {
            if (task instanceof TaskGroup) {
                TaskGroup group = (TaskGroup) task;

                if (group.containsGroup(target)) {
                    return true;
                }
            }
        }

        return false;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public int totalHours() {

        int sum = 0;

        for (TaskNode task : tasks) {
            sum += task.totalHours();
        }

        return sum;
    }

    @Override
    public void print(String indent) {

        System.out.println(
                indent + "+ " + title +
                " (" + totalHours() + " hours)"
        );

        for (TaskNode task : tasks) {
            task.print(indent + "  ");
        }
    }
}