package model;

import model.export.TaskExporter;
import model.sort.sortStrategy;
import java.io.IOException;
import java.util.*;

/** Business logic + Subject of the Observer pattern. Knows nothing about view or controller. */
public class TaskModel {
    private final List<Task> tasks = new ArrayList<>();
    private final List<TaskObserver> observers = new ArrayList<>();
    private int nextId = 1;

    public void attach(TaskObserver o) { observers.add(o); }
    public void detach(TaskObserver o) { observers.remove(o); }

    private void notifyObservers(String event) {
        for (TaskObserver o : observers) o.update(getTasks(), event);
    }

    public void addTask(Task t) {
        t.setId(nextId++);
        tasks.add(t);
        notifyObservers("Task added: " + t.getTitle());
    }

    public void completeTask(int id) {
        find(id).markDone();
        notifyObservers("Task completed: #" + id);
    }

    public void deleteTask(int id) {
        tasks.remove(find(id));
        notifyObservers("Task deleted: #" + id);
    }

    public List<Task> getTasks() { return Collections.unmodifiableList(new ArrayList<>(tasks)); }

    public List<Task> getTasks(sortStrategy strategy) {
        return strategy.sort(getTasks());
    }

    /** The model only knows the TaskExporter interface (STRUCTURAL pattern: Adapter is behind it). */
    public void export(TaskExporter exporter, String path) throws IOException {
        exporter.export(getTasks(), path);
        notifyObservers("Exported to " + path);
    }

    private Task find(int id) {
        for (Task t : tasks) if (t.getId() == id) return t;
        throw new NoSuchElementException("No task with id " + id);
    }
}
