import java.time.LocalDate;

/**
 * A single task in the tracker.
 */
public class Task {

    private final int id;
    private final String title;
    private final String priority;      // High, Medium or Low
    private boolean completed;
    private final LocalDate dueDate;    // may be null if no due date was given

    public Task(int id, String title, String priority, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.completed = false;
        this.dueDate = dueDate;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void markCompleted() {
        this.completed = true;
    }

    @Override
    public String toString() {
        String status = completed ? "[DONE]" : "[ ]   ";
        String due = (dueDate == null) ? "" : "  (due: " + dueDate + ")";
        return status + " #" + id + "  " + title + "  [" + priority + "]" + due;
    }
}
