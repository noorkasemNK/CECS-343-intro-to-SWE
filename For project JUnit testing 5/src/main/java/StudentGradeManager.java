import java.util.ArrayList;
import java.util.List;

public class StudentGradeManager {

    private List<Integer> grades = new ArrayList<>();

    // Add a grade between 0 and 100
    public void addGrade(int grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException(
                "Grade must be between 0 and 100"
            );
        }
        grades.add(grade);
    }

    // Calculate the average grade
    public double calculateAverage() {
        if (grades.isEmpty()) {
            throw new IllegalStateException(
                "No grades available"
            );
        }

        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }

        return (double) sum / grades.size();
    }

    // Determine letter grade
    public String getLetterGrade(double average) {
        if (average < 0 || average > 100) {
            throw new IllegalArgumentException(
                "Invalid average"
            );
        }

        if (average >= 90) return "A";
        if (average >= 80) return "B";
        if (average >= 70) return "C";
        if (average >= 60) return "D";
        return "F";
    }

    // Find highest grade
    public int getHighestGrade() {
        if (grades.isEmpty()) {
            throw new IllegalStateException(
                "No grades available"
            );
        }

        int highest = grades.get(0);

        for (int grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }

        return highest;
    }

    // Find lowest grade
    public int getLowestGrade() {
        if (grades.isEmpty()) {
            throw new IllegalStateException(
                "No grades available"
            );
        }

        int lowest = grades.get(0);

        for (int grade : grades) {
            if (grade < lowest) {
                lowest = grade;
            }
        }

        return lowest;
    }

    // Determine whether the student passed
    public boolean isPassed() {
        return calculateAverage() >= 60;
    }

    // Return total number of grades
    public int getGradeCount() {
        return grades.size();
    }
}
