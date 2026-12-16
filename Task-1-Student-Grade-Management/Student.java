
import java.util.HashMap;
import java.util.Map;

public class Student {

    private int id;
    private String name;
    private Map<String, Integer> grades;

    // Constructor
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new HashMap<>();
    }

    // Get student ID
    public int getId() {
        return id;
    }

    // Get student name
    public String getName() {
        return name;
    }

    // Get a copy of the grades
    public Map<String, Integer> getGrades() {
        return new HashMap<>(grades);
    }

    // Add marks for a subject
    public void addGrade(String subject, int score) {

        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be empty.");
        }

        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100."
            );
        }

        grades.put(subject, score);
    }

    // Calculate average marks
    public double getAverageMarks() {

        if (grades.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (int score : grades.values()) {
            total += score;
        }

        return (double) total / grades.size();
    }

    // Calculate GPA on a 10-point scale
    public double getGPA() {
        return getAverageMarks() / 10.0;
    }
}
