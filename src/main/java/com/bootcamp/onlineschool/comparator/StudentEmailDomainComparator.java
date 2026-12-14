package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;

/**
 * Compares students by email domain ascending, then by name ascending (case-insensitive).
 */
public class StudentEmailDomainComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == s2) return 0;
        if (s1 == null) return 1;
        if (s2 == null) return -1;

        int domainComparison = extractDomain(s1.getEmail())
                .compareToIgnoreCase(extractDomain(s2.getEmail()));
        if (domainComparison != 0) {
            return domainComparison;
        }
        return s1.getName().compareToIgnoreCase(s2.getName());
    }

    private String extractDomain(String email) {
        if (email == null) return "";
        int atIndex = email.indexOf('@');
        return (atIndex >= 0 && atIndex < email.length() - 1)
                ? email.substring(atIndex + 1)
                : "";
    }
}