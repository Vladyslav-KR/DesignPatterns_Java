public class Main {

    public static void main(String[] args) {

        // Сценарій 1: окремі завдання
        System.out.println("Scenario 1: Individual tasks");

        Task task1 = new Task("Create project", 2);
        Task task2 = new Task("Write code", 5);

        task1.print("");
        task2.print("");

        System.out.println(
                "Total hours: " +
                (task1.totalHours() + task2.totalHours())
        );


        // Сценарій 2: група завдань
        System.out.println("\nScenario 2: Task group");

        TaskGroup development = new TaskGroup("Development");

        development.add(new Task("Design", 3));
        development.add(new Task("Programming", 6));
        development.add(new Task("Testing", 2));

        development.print("");

        System.out.println(
                "Group total: " + development.totalHours() + " hours"
        );


        // Сценарій 3: вкладені групи
        System.out.println("\nScenario 3: Nested task groups");

        TaskGroup project = new TaskGroup("Project");

        TaskGroup planning = new TaskGroup("Planning");
        planning.add(new Task("Requirements", 2));
        planning.add(new Task("Documentation", 3));

        TaskGroup implementation = new TaskGroup("Implementation");
        implementation.add(new Task("Backend", 5));
        implementation.add(new Task("Frontend", 4));

        project.add(planning);
        project.add(implementation);
        project.add(new Task("Final review", 2));

        project.print("");

        System.out.println(
                "Project total: " + project.totalHours() + " hours"
        );


        // Перевірка захисту від циклів
        System.out.println("\nCycle protection test");

        try {
            planning.add(project);
        } catch (IllegalArgumentException e) {
            System.out.println("Cycle prevented: " + e.getMessage());
        }
    }
}