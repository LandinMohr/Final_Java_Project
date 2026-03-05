import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    private static int safeIntInput(String prompt) {

        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }
    }

    private static double safeDoubleInput(String prompt) {

        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number.");
            }
        }
    }

    public static void main(String[] args) {

        manager.loadFromFile(); // Load saved students when program starts

        while (true) {

            System.out.println("\n===== Student Records Manager =====");
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Sort Students By ID");
            System.out.println("7. Average GPA");
            System.out.println("8. Quit");

            int choice = safeIntInput("Choose option: ");

            switch (choice) {

                case 1 -> {
                    int id = safeIntInput("Student ID: ");

                    System.out.print("First Name: ");
                    String fn = scanner.nextLine();

                    System.out.print("Last Name: ");
                    String ln = scanner.nextLine();

                    double gpa = safeDoubleInput("GPA: ");

                    Student student = new Student(id, fn, ln, gpa);

                    if (manager.addStudent(student)) {
                        System.out.println("Student added.");
                    } else {
                        System.out.println("Duplicate ID. Not added.");
                    }
                }

                case 2 -> manager.listStudents();

                case 3 -> {
                    int id = safeIntInput("Enter ID to search: ");
                    Student result = manager.searchByIdRecursive(id, 0);

                    if (result != null)
                        System.out.println(result);
                    else
                        System.out.println("Student not found.");
                }

                case 4 -> {
                    int id = safeIntInput("Enter ID to update: ");
                    manager.updateStudent(id, scanner);
                }

                case 5 -> {
                    int id = safeIntInput("Enter ID to remove: ");
                    manager.removeStudent(id);
                }

                case 6 -> manager.sortStudents();

                case 7 -> manager.averageGpa();

                case 8 -> {
                    manager.saveToFile(); // Save before exiting
                    System.out.println("Program exited.");
                    return;
                }

                default -> System.out.println("Invalid menu choice.");
            }
        }
    }
}