import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Holds all tasks in memory and provides add / complete / list operations.
 */
public class TaskList {

    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;   // simple counter so every task gets a unique id

    /** Adds a new task and returns it (so the caller can show its id). */
    public Task addTask(String title, String priority, LocalDate dueDate) {
        Task task = new Task(nextId++, title, priority, dueDate);
        tasks.add(task);
        return task;
    }

    /**
     * Marks the task with the given id as completed.
     * Returns a message describing what happened, so the caller can print it.
     */
    public String completeTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                if (task.isCompleted()) {
                    return "Task #" + id + " is already completed.";
                }
                task.markCompleted();
                return "Task #" + id + " marked as done: " + task.getTitle();
            }
        }
        return "No task found with id " + id + ". Please check the id and try again.";
    }

    /** Prints all tasks, incomplete ones first, completed ones marked [DONE]. */
    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet. Add one from the menu.");
            return;
        }
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator.comparing(Task::isCompleted)
                              .thenComparing(Task::getId));
        System.out.println("---- Your Tasks ----");
        for (Task task : sorted) {
            System.out.println(task);
        }
    }

    /** Stretch goal: prints incomplete tasks that are due today or overdue. */
    public void listDueTodayOrOverdue() {
        LocalDate today = LocalDate.now();
        boolean found = false;
        System.out.println("---- Due Today or Overdue ----");
        for (Task task : tasks) {
            if (!task.isCompleted()
                    && task.getDueDate() != null
                    && !task.getDueDate().isAfter(today)) {
                System.out.println(task);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Nothing due today or overdue. Nice work!");
        }
    }
}
