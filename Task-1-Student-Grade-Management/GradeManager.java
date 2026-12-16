
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class GradeManager {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // Add a new student
    public void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        students.add(new Student(id, name));
        System.out.println("Student added successfully!");
    }

    // Record marks for a student
    public void recordMarks() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student selectedStudent = findStudent(id);

        if (selectedStudent == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter Subject Name: ");
        String subject = scanner.nextLine();

        System.out.print("Enter Marks (0-100): ");
        int marks = scanner.nextInt();

        try {
            selectedStudent.addGrade(subject, marks);
            System.out.println("Marks recorded successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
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

    // Calculate GPA for a student
    private double calculateGPA(Student student) {
        Map<String, Integer> grades = student.getGrades();

        if (grades.isEmpty()) {
            return 0.0;
        }

        int total = 0;

        for (int marks : grades.values()) {
            total += marks;
        }

        return (total / (double) grades.size()) / 10.0;
    }

    // Calculate class average
    public void calculateClassAverage() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        double total = 0;
        int count = 0;

        for (Student student : students) {
            for (int marks : student.getGrades().values()) {
                total += marks;
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No marks recorded yet.");
            return;
        }

        System.out.printf("Class Average: %.2f%n", total / count);
    }

    // Calculate median of all recorded marks
    public void calculateMedian() {
        ArrayList<Integer> allMarks = new ArrayList<>();

        for (Student student : students) {
            allMarks.addAll(student.getGrades().values());
        }

        if (allMarks.isEmpty()) {
            System.out.println("No marks recorded yet.");
            return;
        }

        Collections.sort(allMarks);

        int size = allMarks.size();
        double median;

        if (size % 2 == 0) {
            median = (allMarks.get(size / 2 - 1)
                    + allMarks.get(size / 2)) / 2.0;
        } else {
            median = allMarks.get(size / 2);
        }

        System.out.println("Class Median: " + median);
    }

    // Generate an individual student report card
    public void generateReportCard() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\n===== STUDENT REPORT CARD =====");
        System.out.println("Student ID: " + student.getId());
        System.out.println("Student Name: " + student.getName());

        Map<String, Integer> grades = student.getGrades();

        if (grades.isEmpty()) {
            System.out.println("No marks recorded.");
            return;
        }

        System.out.println("\nSubject-wise Marks:");

        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.printf("GPA: %.2f / 10.0%n", calculateGPA(student));
        System.out.println("===============================");
    }

    // Display all students
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        for (Student student : students) {
            System.out.println(
                student.getId() + " - " + student.getName()
            );
        }
    }

    // Main menu
    public void start() {
        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Record Marks");
            System.out.println("3. Calculate Class Average");
            System.out.println("4. Calculate Class Median");
            System.out.println("5. Generate Report Card");
            System.out.println("6. Display Students");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    recordMarks();
                    break;
                case 3:
                    calculateClassAverage();
                    break;
                case 4:
                    calculateMedian();
                    break;
                case 5:
                    generateReportCard();
                    break;
                case 6:
                    displayStudents();
                    break;
                case 0:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    public static void main(String[] args) {
        GradeManager manager = new GradeManager();
        manager.start();
    }
}

