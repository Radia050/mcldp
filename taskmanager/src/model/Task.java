package model;


import java.time.LocalDate;

/** A task. Created through its Builder (CREATIONAL pattern: Builder). */
public class Task {
    public enum Priority { LOW, MEDIUM, HIGH }

    private int id;
    private final String title;
    private final String description;
    private final Priority priority;
    private final LocalDate dueDate;
    private boolean done;

    private Task(Builder b) {
        this.title = b.title;
        this.description = b.description;
        this.priority = b.priority;
        this.dueDate = b.dueDate;
        this.done = false;
    }

    void setId(int id) { this.id = id; }          // package-private: only TaskModel assigns ids
    void markDone() { this.done = true; }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Priority getPriority() { return priority; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isDone() { return done; }

    @Override
    public String toString() {
        return String.format("#%d [%s] %s | %s | due: %s | %s", id, done ? "x" : " ", title,
                priority, dueDate == null ? "-" : dueDate, description.isEmpty() ? "(no description)" : description);
    }

    public static class Builder {
        private final String title;                 // mandatory
        private String description = "";           // optional
        private Priority priority = Priority.MEDIUM;
        private LocalDate dueDate;

        public Builder(String title) { this.title = title; }
        public Builder description(String d) { this.description = d == null ? "" : d; return this; }
        public Builder priority(Priority p) { this.priority = p; return this; }
        public Builder dueDate(LocalDate d) { this.dueDate = d; return this; }

        public Task build() {
            if (title == null || title.trim().isEmpty())
                throw new IllegalArgumentException("Title cannot be empty");
            return new Task(this);
        }
    }
}
