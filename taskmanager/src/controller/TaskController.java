package controller;

import model.Task;
import model.TaskModel;
import model.export.PdfExporterAdapter;
import model.sort.AlphabeticalSortStrategy;
import model.sort.DueDateSortStrategy;
import model.sort.PrioritySortStrategy;
import view.ConsoleView;
import java.time.LocalDate;

/** The Controller: translates user input into model calls. */
public class TaskController {
    private final TaskModel model;
    private final ConsoleView view;

    public TaskController(TaskModel model, ConsoleView view) {
        this.model = model;
        this.view = view;
        model.attach(view);                      // register the view as observer
    }

    public void run() {
        while (true) {
            view.showMenu();
            String choice = view.ask("Choice");
            if (choice == null || choice.equals("0")) return;
            try {
                switch (choice) {
                    case "1": addTask(); break;
                    case "2": model.completeTask(Integer.parseInt(view.ask("Task id"))); break;
                    case "3": model.deleteTask(Integer.parseInt(view.ask("Task id"))); break;
                    case "4": model.export(new PdfExporterAdapter(), "tasks_report.pdf.txt"); break;
                    case "5": view.showTasks("Tasks sorted by priority", model.getTasks(new PrioritySortStrategy())); break;
                    case "6": view.showTasks("Tasks sorted by due date", model.getTasks(new DueDateSortStrategy())); break;
                    case "7": view.showTasks("Tasks sorted alphabetically", model.getTasks(new AlphabeticalSortStrategy())); break;
                    default: view.showMessage("Unknown choice");
                }
            } catch (Exception e) {
                view.showMessage("Error: " + e.getMessage());
            }
        }
    }

    private void addTask() {
        Task.Builder b = new Task.Builder(view.ask("Title"));

        String d = view.ask("Description (optional)");

        if (d != null && !d.isEmpty()) b.description(d);
        
        String p = view.ask("Priority LOW/MEDIUM/HIGH (optional)");
        if (p != null && !p.isEmpty()) b.priority(Task.Priority.valueOf(p.toUpperCase()));
        String due = view.ask("Due date YYYY-MM-DD (optional)");
        if (due != null && !due.isEmpty()) b.dueDate(LocalDate.parse(due));
        model.addTask(b.build());
    }
}
