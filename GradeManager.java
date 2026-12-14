
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Scanner;

public class GradeManager {

    private ArrayList<Student> students;
    private Scanner scanner;

    // Constructor
    public GradeManager() {
        students = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    // Display menu
    public void displayMenu() {

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Record Marks");
            System.out.println("3. Compute Class Average & Median");
            System.out.println("4. Generate Report Cards");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    recordMarks();
                    break;

                case 3:
                    calculateClassStatistics();
                    break;

                case 4:
                    generateReportCards();
                    break;

                case 5:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);
    }

    // Read an integer safely
    private int readInt() {

        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }

    // Find student using ID
    private Student findStudent(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // Option 1: Add Student
    private void addStudent() {

        System.out.print("Enter student ID: ");
        int id = readInt();

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Student name cannot be empty.");
            return;
        }

        Student student = new Student(id, name);
        students.add(student);

        System.out.println("Student added successfully!");
    }

    // Option 2: Record Marks
    private void recordMarks() {

        if (students.isEmpty()) {
            System.out.println("Please add a student first.");
            return;
        }

        System.out.print("Enter student ID: ");
        int id = readInt();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter subject name: ");
        String subject = scanner.nextLine().trim();

        System.out.print("Enter marks (0-100): ");
        int score = readInt();

        try {
            student.addGrade(subject, score);
            System.out.println("Marks recorded successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Option 3: Calculate Class Average and Median
    private void calculateClassStatistics() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        ArrayList<Double> averages = new ArrayList<>();

        double total = 0;
        int count = 0;

        for (Student student : students) {

            if (!student.getGrades().isEmpty()) {
                double average = student.getAverageMarks();

                averages.add(average);
                total += average;
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No marks have been recorded yet.");
            return;
        }

        Collections.sort(averages);

        double classAverage = total / count;
        double median;

        int size = averages.size();

        if (size % 2 == 0) {
            median = (averages.get(size / 2 - 1)
                    + averages.get(size / 2)) / 2.0;
        } else {
            median = averages.get(size / 2);
        }

        System.out.printf("Class Average: %.2f%n", classAverage);
        System.out.printf("Class Median: %.2f%n", median);
    }

    // Option 4: Generate Report Cards
    private void generateReportCards() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n================ STUDENT REPORT CARDS ================");

        System.out.println(String.format(
            "%-8s %-20s %-30s %10s %8s",
            "ID", "NAME", "SUBJECTS & MARKS", "AVERAGE", "GPA"
        ));

        System.out.println(
            "--------------------------------------------------------------------------"
        );

        for (Student student : students) {

            StringBuilder subjectDetails = new StringBuilder();

            for (Map.Entry<String, Integer> entry
                    : student.getGrades().entrySet()) {

                if (subjectDetails.length() > 0) {
                    subjectDetails.append(", ");
                }

                subjectDetails.append(entry.getKey())
                              .append(": ")
                              .append(entry.getValue());
            }

            if (subjectDetails.length() == 0) {
                subjectDetails.append("No marks recorded");
            }

            System.out.println(String.format(
                "%-8d %-20s %-30s %10.2f %8.2f",
                student.getId(),
                student.getName(),
                subjectDetails,
                student.getAverageMarks(),
                student.getGPA()
            ));
        }
    }

    // Main method
    public static void main(String[] args) {

        GradeManager manager = new GradeManager();

        manager.displayMenu();
    }
}
