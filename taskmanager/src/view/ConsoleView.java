package view;

import model.Task;
import model.TaskObserver;
import java.util.List;
import java.util.Scanner;

/** The View. It is an Observer: it refreshes itself automatically whenever the model changes. */
public class ConsoleView implements TaskObserver {
    private final Scanner in = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n1) Add task  2) Complete task  3) Delete task  4) Export report"
                + "\n5) Sort by priority  6) Sort by due date  7) Sort alphabetically"
                + "\n0) Quit");
    }
    public String ask(String prompt) { System.out.print(prompt + ": "); return in.hasNextLine() ? in.nextLine().trim() : null; }
    public void showMessage(String m) { System.out.println(m); }

    public void showTasks(String heading, List<Task> tasks) {
        System.out.println("\n--- " + heading + " ---");
        if (tasks.isEmpty()) System.out.println("(no tasks)");
        for (Task t : tasks) System.out.println(t);
    }

    @Override
    public void update(List<Task> tasks, String event) {
        System.out.println("\n--- " + event + " ---");
        if (tasks.isEmpty()) System.out.println("(no tasks)");
        for (Task t : tasks) System.out.println(t);
    }
}
