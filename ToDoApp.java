import java.util.ArrayList;
import java.util.Scanner;

public class ToDoApp {
    private static ArrayList<String> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = getChoice();

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    removeTask();
                    break;
                case 4:
                    System.out.println("✅ Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("⚠ Invalid choice. Please try again.");
            }
        } while (choice != 4);
    }

    private static void showMenu() {
        System.out.println("\n=== 📋 TO-DO LIST APP ===");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Remove Task");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("⚠ Please enter a valid number!");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static void addTask() {
        scanner.nextLine(); // consume newline
        System.out.print("Enter task: ");
        String task = scanner.nextLine();
        tasks.add(task);
        System.out.println("✅ Task added!");
    }

    private static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("📭 No tasks yet!");
        } else {
            System.out.println("\nYour Tasks:");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    private static void removeTask() {
        viewTasks();
        if (!tasks.isEmpty()) {
            System.out.print("Enter task number to remove: ");
            int taskNumber = getChoice();
            if (taskNumber > 0 && taskNumber <= tasks.size()) {
                tasks.remove(taskNumber - 1);
                System.out.println("🗑 Task removed!");
            } else {
                System.out.println("⚠ Invalid task number!");
            }
        }
    }
}
