package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;

/**
 * Compares students by GPA descending, then by name ascending (case-insensitive).
 */
public class StudentGpaNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == s2) return 0;
        if (s1 == null) return 1;
        if (s2 == null) return -1;

        int gpaComparison = Double.compare(s2.getGpa(), s1.getGpa());
        if (gpaComparison != 0) {
            return gpaComparison;
        }
        return s1.getName().compareToIgnoreCase(s2.getName());
    }
}