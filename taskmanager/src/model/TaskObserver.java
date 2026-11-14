package model;

import java.util.List;

/** BEHAVIORAL pattern: Observer (observer interface). Lives in the model so the model never depends on the view. */
public interface TaskObserver {
    void update(List<Task> tasks, String event);
}
