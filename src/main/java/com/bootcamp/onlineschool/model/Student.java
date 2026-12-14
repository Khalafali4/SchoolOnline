package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Student class demonstrating:
 * - Inheritance from User and Polymorphism
 * - Encapsulation (private fields, public getters/setters with validation)
 * - Constructor overloading
 * - Course enrollment and weighted GPA calculation
 */
public class Student extends User {
    private static final Map<String, Double> GRADE_POINTS = Map.of(
            "A", 4.0,
            "B", 3.0,
            "C", 2.0,
            "D", 1.0,
            "F", 0.0
    );

    private int age;
    private double gpa;
    private List<Course> enrolledCourses;

    // Constructor with required fields including age (Exercise 1)
    public Student(String studentId, String name, String email, int age) {
        this(studentId, name, email, age, 0.0);
    }

    // Constructor with all fields including age and GPA (Exercise 1)
    public Student(String studentId, String name, String email, int age, double gpa) {
        super(studentId, name, email);
        setAge(age);
        setGpa(gpa);
        this.enrolledCourses = new ArrayList<>();
    }

    // Backward-compatible constructors matching original Student class
    public Student(String studentId, String name, String email) {
        this(studentId, name, email, 18, 0.0);
    }

    public Student(String studentId, String name, String email, double gpa) {
        this(studentId, name, email, 18, gpa);
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public String getStudentId() {
        return getId();
    }

    public void setStudentId(String studentId) {
        setId(studentId);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 16 && age <= 100) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }

    // Exercise 2: Validate email format (instance method matching original signature)
    public boolean isValidEmail() {
        return isValidEmail(getEmail());
    }

    // Exercise 2: Static helper for direct email string validation
    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        String normalized = email.trim().toLowerCase();
        int atIndex = normalized.indexOf('@');
        return atIndex > 0
                && normalized.contains(".")
                && normalized.endsWith("@school.edu")
                && normalized.indexOf('@', atIndex + 1) == -1;
    }

    // Exercise 4: Enroll in a course (prevents duplicates)
    public boolean enrollInCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (enrolledCourses.contains(course)) {
            return false;
        }
        return enrolledCourses.add(course);
    }

    // Exercise 4: Drop a course by courseId
    public boolean dropCourse(String courseId) {
        if (courseId == null || courseId.isBlank()) {
            return false;
        }
        return enrolledCourses.removeIf(c -> c.getCourseId().equals(courseId.trim()));
    }

    // Exercise 4: Get enrolled courses
    public List<Course> getEnrolledCourses() {
        return Collections.unmodifiableList(enrolledCourses);
    }

    // Exercise 4: Get sum of enrolled course credits
    public int getTotalCredits() {
        return enrolledCourses.stream()
                .mapToInt(Course::getCredits)
                .sum();
    }

    // Exercise 5: Calculate credit-weighted GPA and update student's gpa field
    public double calculateGpa(Map<Course, String> grades) {
        if (grades == null || grades.isEmpty()) {
            this.gpa = 0.0;
            return this.gpa;
        }

        double totalWeightedPoints = 0.0;
        int totalCredits = 0;

        for (Map.Entry<Course, String> entry : grades.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();

            if (course == null) {
                throw new IllegalArgumentException("Course cannot be null");
            }
            if (grade == null || !GRADE_POINTS.containsKey(grade.trim().toUpperCase())) {
                throw new IllegalArgumentException("Invalid grade: " + grade);
            }

            double points = GRADE_POINTS.get(grade.trim().toUpperCase());
            totalWeightedPoints += points * course.getCredits();
            totalCredits += course.getCredits();
        }

        this.gpa = (totalCredits == 0) ? 0.0 : (totalWeightedPoints / totalCredits);
        return this.gpa;
    }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', age=%d, gpa=%.2f}",
                getStudentId(), getName(), getEmail(), age, gpa);
    }
}