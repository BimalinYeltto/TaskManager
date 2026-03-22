import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter task: ");
                String task = sc.nextLine().trim();
                if (!task.isEmpty()) {
                    tasks.add(task);
                    System.out.println("Task added.");
                    System.out.println("Total tasks: " + tasks.size()); 
                } else {
                    System.out.println("Task cannot be empty.");
                }

            } else if (choice == 2) {
                if (tasks.isEmpty()) {
                    System.out.println("No tasks found.");
                } else {
                    System.out.println("\n--- Task List ---");
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }
                    System.out.println("Total tasks: " + tasks.size()); 
                }

            } else if (choice == 3) {
                if (tasks.isEmpty()) {
                    System.out.println("No tasks to delete.");
                    continue;
                }
                System.out.print("Enter task number to delete: ");
                try {
                    int num = Integer.parseInt(sc.nextLine().trim());
                    if (num >= 1 && num <= tasks.size()) {
                        System.out.println("Deleted: " + tasks.remove(num - 1));
                        System.out.println("Total tasks: " + tasks.size()); 
                    } else {
                        System.out.println("Invalid number. Enter between 1 and " + tasks.size() + ".");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                }

            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println("Invalid choice. Pick 1–4.");
            }
        }

        sc.close();
    }
}