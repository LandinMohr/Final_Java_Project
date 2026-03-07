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
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static double safeGpaInput(String prompt) {

        while (true) {
            try {
                System.out.print(prompt);
                double gpa = Double.parseDouble(scanner.nextLine());

                if (gpa < 0 || gpa > 4) {
                    System.out.println("GPA must be between 0.0 and 4.0.");
                    continue;
                }

                return gpa;

            } catch (Exception e) {
                System.out.println("GPA must be a number.");
            }
        }
    }

    private static String safeNameInput(String prompt) {

        while (true) {

            System.out.print(prompt);
            String name = scanner.nextLine().trim();

            if (name.length() < 3) {
                System.out.println("Name must be at least 3 letters.");
                continue;
            }

            if (!name.matches("[a-zA-Z]+")) {
                System.out.println("Name can only contain letters.");
                continue;
            }

            return name;
        }
    }

    private static void printMenu() {

        System.out.println("\n==================================");
        System.out.println("        STUDENT MANAGER");
        System.out.println("==================================");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search Student By ID");
        System.out.println("4. Update Student");
        System.out.println("5. Remove Student");
        System.out.println("6. Sort Students By ID");
        System.out.println("7. Average GPA");
        System.out.println("8. Quit");
        System.out.println("==================================");
    }

    public static void main(String[] args) {

        manager.loadFromFile();

        while (true) {

            printMenu();

            int choice = safeIntInput("Choose option: ");

            switch (choice) {

                case 1 -> {

                    int id = safeIntInput("Student ID: ");

                    String firstName = safeNameInput("First Name: ");
                    String lastName = safeNameInput("Last Name: ");

                    double gpa = safeGpaInput("GPA: ");

                    Student student = new Student(id, firstName, lastName, gpa);

                    if (manager.addStudent(student)) {
                        System.out.println("\nStudent added successfully.");
                    } else {
                        System.out.println("\nDuplicate ID. Student not added.");
                    }
                }

                case 2 -> {
                    System.out.println("\n========== STUDENT LIST ==========");
                    manager.listStudents();
                    System.out.println("==================================");
                }

                case 3 -> {

                    int id = safeIntInput("Enter ID to search: ");
                    Student result = manager.searchByIdRecursive(id, 0);

                    if (result != null) {
                        System.out.println("\n----------- STUDENT FOUND -----------");
                        System.out.println(result);
                        System.out.println("-------------------------------------");
                    } else {
                        System.out.println("Student not found.");
                    }
                }

                case 4 -> {

                    int id = safeIntInput("Enter ID to update: ");
                    manager.updateStudent(id, scanner);
                }

                case 5 -> {

                    int id = safeIntInput("Enter ID to remove: ");
                    manager.removeStudent(id, scanner);
                }

                case 6 -> manager.sortStudents();

                case 7 -> manager.averageGpa();

                case 8 -> {

                    manager.saveToFile();
                    System.out.println("\nSaving students...");
                    System.out.println("Program exited.");
                    return;
                }

                default -> System.out.println("Invalid menu choice.");
            }
        }
    }
}