import controller.TaskController;
import model.TaskModel;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        new TaskController(new TaskModel(), new ConsoleView()).run();
    }
}
