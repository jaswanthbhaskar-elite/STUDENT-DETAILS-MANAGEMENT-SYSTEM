import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Try-with-resources ensures Scanner is closed automatically
        try (Scanner sc = new Scanner(System.in)) {

            StudentManager manager = new StudentManager();

            while (true) {

                System.out.println("\n--- Student Management System ---");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Sort Students");
                System.out.println("5. Exit");

                System.out.print("Enter choice: ");
                int choice;

                // Handle invalid input
                if (sc.hasNextInt()) {
                    choice = sc.nextInt();
                    sc.nextLine(); // Consume the leftover newline
                } else {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.nextLine(); // Clear invalid input
                    continue;
                }

                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine(); // Consume newline

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine(); // Consume newline

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();
                        sc.nextLine(); // Consume newline

                        manager.addStudent(new Student(id, name, age, course, marks));
                        break;

                    case 2:
                        manager.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter student ID to search: ");
                        if (sc.hasNextInt()) {
                            int searchId = sc.nextInt();
                            sc.nextLine(); // Consume newline
                            manager.searchStudent(searchId);
                        } else {
                            System.out.println("Invalid ID!");
                            sc.nextLine(); // Clear invalid input
                        }
                        break;

                    case 4:
                        manager.sortStudents();
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        return; // Scanner will auto-close because of try-with-resources

                    default:
                        System.out.println("Invalid choice! Please select 1-5.");
                }
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}