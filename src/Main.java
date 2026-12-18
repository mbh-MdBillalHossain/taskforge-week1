import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * TaskForge: Personal Task & Habit Tracker
 * Week 1 - Java console program (SkillMe Java / Spring Boot internship)
 *
 * Menu-driven console app to add, list and complete tasks in memory.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskList taskList = new TaskList();

        System.out.println("=====================================");
        System.out.println("  TaskForge - Personal Task Tracker");
        System.out.println("=====================================");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addTask(scanner, taskList);
                    break;
                case "2":
                    taskList.listTasks();
                    break;
                case "3":
                    completeTask(scanner, taskList);
                    break;
                case "4":
                    taskList.listDueTodayOrOverdue();
                    break;
                case "5":
                    running = false;
                    System.out.println("Goodbye! Keep building.");
                    break;
                default:
                    System.out.println("Invalid option. Please enter a number from 1 to 5.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("1) Add task");
        System.out.println("2) List tasks");
        System.out.println("3) Complete task");
        System.out.println("4) List tasks due today or overdue");
        System.out.println("5) Exit");
        System.out.print("Choose an option: ");
    }

    private static void addTask(Scanner scanner, TaskList taskList) {
        System.out.print("Task title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty. Task not added.");
            return;
        }

        System.out.print("Priority (High / Medium / Low): ");
        String priority = scanner.nextLine().trim();
        if (priority.isEmpty()) {
            priority = "Medium";
        } else {
            // Normalise capitalisation, e.g. "high" -> "High"
            priority = priority.substring(0, 1).toUpperCase()
                    + priority.substring(1).toLowerCase();
        }

        System.out.print("Due date (yyyy-MM-dd, or press Enter to skip): ");
        String dueText = scanner.nextLine().trim();
        LocalDate dueDate = null;
        if (!dueText.isEmpty()) {
            try {
                dueDate = LocalDate.parse(dueText);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format, task will be added without a due date.");
            }
        }

        Task task = taskList.addTask(title, priority, dueDate);
        System.out.println("Added: " + task);
    }

    private static void completeTask(Scanner scanner, TaskList taskList) {
        System.out.print("Enter the id of the task to complete: ");
        String input = scanner.nextLine().trim();
        try {
            int id = Integer.parseInt(input);
            System.out.println(taskList.completeTask(id));
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric id.");
        }
    }
}
