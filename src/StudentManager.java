import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Student {

    private int studentId;
    private String firstName;
    private String lastName;
    private double gpa;

    public Student(int studentId, String firstName, String lastName, double gpa) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gpa = gpa;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getGpa() {
        return gpa;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "ID: " + studentId +
                ", Name: " + firstName + " " + lastName +
                ", GPA: " + gpa;
    }
}

class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.txt";

    private boolean isDuplicateId(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) return true;
        }
        return false;
    }

    public boolean addStudent(Student student) {

        if (isDuplicateId(student.getStudentId())) {
            return false;
        }

        students.add(student);
        return true;
    }

    public void listStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public Student searchByIdRecursive(int id, int index) {

        if (index >= students.size()) return null;

        if (students.get(index).getStudentId() == id)
            return students.get(index);

        return searchByIdRecursive(id, index + 1);
    }

    public void removeStudent(int id, Scanner scanner) {

    Student target = searchByIdRecursive(id, 0);

    if (target == null) {
        System.out.println("Student not found.");
        return;
    }

    System.out.println("\nStudent Found:");
    System.out.println(target);

    System.out.print("Are you sure you want to delete this student? (y/n): ");
    String confirm = scanner.nextLine().trim().toLowerCase();

    if (confirm.equals("y") || confirm.equals("yes")) {
        students.remove(target);
        System.out.println("Student removed.");
    } else {
        System.out.println("Deletion cancelled.");
    }
}

    public void updateStudent(int id, Scanner scanner) {

        Student student = searchByIdRecursive(id, 0);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        while (true) {

            System.out.println("\nWhat would you like to update?");
            System.out.println("1. First Name");
            System.out.println("2. Last Name");
            System.out.println("3. GPA");
            System.out.println("4. Cancel");

            int choice;

            try {
                System.out.print("Choose option: ");
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid choice.");
                continue;
            }

            switch (choice) {

                case 1 -> {
                    System.out.print("New First Name: ");
                    student.setFirstName(scanner.nextLine());
                    System.out.println("First name updated.");
                }

                case 2 -> {
                    System.out.print("New Last Name: ");
                    student.setLastName(scanner.nextLine());
                    System.out.println("Last name updated.");
                }

                case 3 -> {
                    while (true) {
                        try {
                            System.out.print("New GPA: ");
                            double gpa = Double.parseDouble(scanner.nextLine());
                            student.setGpa(gpa);
                            System.out.println("GPA updated.");
                            break;
                        } catch (Exception e) {
                            System.out.println("Invalid GPA. Try again.");
                        }
                    }
                }

                case 4 -> {
                    System.out.println("Update cancelled.");
                    return;
                }

                default -> System.out.println("Invalid option.");
            }
        }
    }

    public void sortStudents() {
        students.sort(Comparator.comparingInt(Student::getStudentId));
        System.out.println("Students sorted by ID.");
    }

    public void averageGpa() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        double sum = 0;

        for (Student s : students) {
            sum += s.getGpa();
        }

        System.out.println("Average GPA = " + (sum / students.size()));
    }

    public void saveToFile() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {
                writer.write(s.getStudentId() + "," +
                        s.getFirstName() + "," +
                        s.getLastName() + "," +
                        s.getGpa());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public void loadFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length == 4) {

                    int id = Integer.parseInt(parts[0]);
                    String fn = parts[1];
                    String ln = parts[2];
                    double gpa = Double.parseDouble(parts[3]);

                    students.add(new Student(id, fn, ln, gpa));
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }
}