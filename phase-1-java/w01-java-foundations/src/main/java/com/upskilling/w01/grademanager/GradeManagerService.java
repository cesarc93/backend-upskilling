package com.upskilling.w01.grademanager;

public class GradeManagerService {

    public static final double MIN_GRADE = 0.0;
    public static final double MAX_GRADE = 10.0;

    private final String[] students;
    private final double[] grades;
    private int count;

    public GradeManagerService(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.students = new String[capacity];
        this.grades = new double[capacity];
        this.count = 0;
    }

    public void addGrade(String studentName, double grade) {
        validateName(studentName);
        validateGrade(grade);
        if (count >= grades.length) {
            throw new IllegalStateException("Grade book is full");
        }
        students[count] = studentName.trim();
        grades[count] = grade;
        count++;
    }

    public double calculateAverage() {
        ensureNotEmpty();
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += grades[i];
        }
        return sum / count;
    }

    public double findMax() {
        ensureNotEmpty();
        double max = grades[0];
        for (int i = 1; i < count; i++) {
            if (grades[i] > max) {
                max = grades[i];
            }
        }
        return max;
    }

    public double findMin() {
        ensureNotEmpty();
        double min = grades[0];
        for (int i = 1; i < count; i++) {
            if (grades[i] < min) {
                min = grades[i];
            }
        }
        return min;
    }

    public int countPassed(double passingScore) {
        validateGrade(passingScore);
        int passed = 0;
        for (int i = 0; i < count; i++) {
            if (grades[i] >= passingScore) {
                passed++;
            }
        }
        return passed;
    }

    public int[] gradeDistribution() {
        // Índices: 0 -> A (9-10), 1 -> B (8-8.9), 2 -> C (7-7.9), 3 -> D (6-6.9), 4 -> F (<6)
        int[] distribution = new int[5];
        for (int i = 0; i < count; i++) {
            double g = grades[i];
            if (g >= 9.0) {
                distribution[0]++;
            } else if (g >= 8.0) {
                distribution[1]++;
            } else if (g >= 7.0) {
                distribution[2]++;
            } else if (g >= 6.0) {
                distribution[3]++;
            } else {
                distribution[4]++;
            }
        }
        return distribution;
    }

    public int size() {
        return count;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be blank");
        }
    }

    private void validateGrade(double grade) {
        if (Double.isNaN(grade)  || grade < MIN_GRADE || grade > MAX_GRADE) {
            throw new IllegalArgumentException("Grade must be between 0 and 10");
        }
    }

    private void ensureNotEmpty() {
        if (count == 0) {
            throw new IllegalStateException("No grades recorded yet");
        }
    }
}