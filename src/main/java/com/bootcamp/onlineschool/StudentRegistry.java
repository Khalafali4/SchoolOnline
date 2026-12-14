package com.bootcamp.onlineschool;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.bootcamp.onlineschool.model.Student;

/**
 * StudentRegistry class demonstrating:
 * - Collections (ArrayList, HashMap)
 * - Iteration (for-each, Iterator)
 * - Streams API
 * - Lambda expressions
 * - Sorting
 */
public class StudentRegistry {
    private List<Student> students;
    private Map<String, Student> studentMap;
    
    public StudentRegistry() {
        this.students = new ArrayList<>();
        this.studentMap = new HashMap<>();
    }
    
    /**
     * Add a student to the registry
     */
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (!student.isValidEmail()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        students.add(student);
        studentMap.put(student.getStudentId(), student);
    }
    
    /**
     * Remove a student by ID
     */
    public boolean removeStudent(String studentId) {
        Student student = studentMap.remove(studentId);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }
    
    /**
     * Find a student by ID
     */
    public Student findStudentById(String studentId) {
        return studentMap.get(studentId);
    }
    
    /**
     * Find students by name (partial match)
     */
    public List<Student> findStudentsByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get all students sorted by name
     */
    public List<Student> getAllStudentsSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }
    
    /**
     * Get all students sorted by GPA (descending)
     */
    public List<Student> getAllStudentsSortedByGpa() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }
    
    /**
     * Get students with GPA above threshold
     */
    public List<Student> getStudentsWithHighGpa(double threshold) {
        return students.stream()
                .filter(s -> s.getGpa() >= threshold)
                .collect(Collectors.toList());
    }
    
    /**
     * Display all students
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in registry");
            return;
        }
        students.forEach(System.out::println);
    }
    
    /**
     * Get total number of students
     */
    public int getStudentCount() {
        return students.size();
    }
    
    /**
     * Get average GPA
     */
    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }
    
    /**
     * Clear all students
     */
    public void clear() {
        students.clear();
        studentMap.clear();
    }
    /**
 * Exercise 3: Finds a student by email (case-insensitive).
 */
public Student findStudentByEmail(String email) {
    if (email == null || email.isBlank()) {
        return null;
    }
    String target = email.trim();
    return students.stream()
            .filter(s -> s.getEmail() != null && s.getEmail().equalsIgnoreCase(target))
            .findFirst()
            .orElse(null);
}

/**
 * Exercise 6: Finds students whose GPA falls within [min, max] inclusive.
 */
public List<Student> findStudentsByGpaRange(double min, double max) {
    if (min > max) {
        return Collections.emptyList();
    }
    return students.stream()
            .filter(s -> s.getGpa() >= min && s.getGpa() <= max)
            .collect(Collectors.toList());
}

/**
 * Exercise 6: Finds students matching the given email domain (case-insensitive).
 */
public List<Student> findStudentsByEmailDomain(String domain) {
    if (domain == null || domain.isBlank()) {
        return Collections.emptyList();
    }
    String normalized = domain.trim().toLowerCase();
    String suffix = normalized.startsWith("@") ? normalized : "@" + normalized;

    return students.stream()
            .filter(s -> s.getEmail() != null && s.getEmail().toLowerCase().endsWith(suffix))
            .collect(Collectors.toList());
}

/**
 * Exercise 8: Returns a sorted list of students using the provided comparator.
 */
public List<Student> getAllStudentsSorted(Comparator<Student> comparator) {
    if (comparator == null) {
        throw new IllegalArgumentException("Comparator cannot be null");
    }
    return students.stream()
            .sorted(comparator)
            .collect(Collectors.toList());
}

/**
 * Exercise 9: Returns the count of students in each GPA bracket (A-F).
 */
public Map<String, Integer> getGpaDistribution() {
    Map<String, Integer> distribution = new LinkedHashMap<>();
    distribution.put("A", 0);
    distribution.put("B", 0);
    distribution.put("C", 0);
    distribution.put("D", 0);
    distribution.put("F", 0);

    students.stream()
            .map(s -> mapGpaToLetter(s.getGpa()))
            .forEach(letter -> distribution.merge(letter, 1, Integer::sum));

    return distribution;
}

private String mapGpaToLetter(double gpa) {
    if (gpa >= 3.7) return "A";
    if (gpa >= 2.7) return "B";
    if (gpa >= 1.7) return "C";
    if (gpa >= 1.0) return "D";
    return "F";
}

/**
 * Exercise 9: Returns the top N students sorted by GPA descending.
 */
public List<Student> getTopStudents(int n) {
    if (n <= 0 || students.isEmpty()) {
        return Collections.emptyList();
    }
    return students.stream()
            .sorted(Comparator.comparingDouble(Student::getGpa).reversed()
                    .thenComparing(Student::getName, String.CASE_INSENSITIVE_ORDER))
            .limit(n)
            .collect(Collectors.toList());
}

/**
 * Exercise 9: Returns students at or above the given GPA percentile (0-100).
 */
public List<Student> getStudentsByGpaPercentile(double percentile) {
    if (percentile < 0.0 || percentile > 100.0) {
        throw new IllegalArgumentException("Percentile must be between 0 and 100");
    }
    if (students.isEmpty()) {
        return Collections.emptyList();
    }

    List<Double> sortedGpas = students.stream()
            .map(Student::getGpa)
            .sorted()
            .collect(Collectors.toList());

    double threshold = computePercentileThreshold(sortedGpas, percentile);

    return students.stream()
            .filter(s -> s.getGpa() >= threshold)
            .sorted(Comparator.comparingDouble(Student::getGpa).reversed()
                    .thenComparing(Student::getName, String.CASE_INSENSITIVE_ORDER))
            .collect(Collectors.toList());
}

private double computePercentileThreshold(List<Double> sortedValues, double percentile) {
    int size = sortedValues.size();
    if (size == 1) {
        return sortedValues.get(0);
    }
    double position = (percentile / 100.0) * (size - 1);
    int lowerIndex = (int) Math.floor(position);
    int upperIndex = (int) Math.ceil(position);

    if (lowerIndex == upperIndex) {
        return sortedValues.get(lowerIndex);
    }
    double weight = position - lowerIndex;
    return sortedValues.get(lowerIndex)
            + weight * (sortedValues.get(upperIndex) - sortedValues.get(lowerIndex));
}
}
