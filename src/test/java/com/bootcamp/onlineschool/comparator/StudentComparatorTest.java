package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StudentComparatorTest {

    @Test
    void testStudentNameComparatorCaseInsensitiveAndNulls() {
        Student s1 = new Student("1", "charlie", "c@school.edu", 20, 3.2);
        Student s2 = new Student("2", "Alice", "a@school.edu", 21, 3.8);
        Student s3 = new Student("3", "bob", "b@school.edu", 22, 3.5);

        List<Student> list = new ArrayList<>(Arrays.asList(s1, null, s2, s3));
        list.sort(new StudentNameComparator());

        assertEquals("Alice", list.get(0).getName());
        assertEquals("bob", list.get(1).getName());
        assertEquals("charlie", list.get(2).getName());
        assertNull(list.get(3));
    }

    @Test
    void testStudentGpaNameComparatorWithTieBreaking() {
        Student s1 = new Student("1", "Zack", "z@school.edu", 20, 3.8);
        Student s2 = new Student("2", "Anna", "a@school.edu", 21, 3.8);
        Student s3 = new Student("3", "Bob", "b@school.edu", 22, 4.0);

        List<Student> list = new ArrayList<>(List.of(s1, s2, s3));
        list.sort(new StudentGpaNameComparator());

        assertEquals("Bob", list.get(0).getName());
        assertEquals("Anna", list.get(1).getName());
        assertEquals("Zack", list.get(2).getName());
    }

    @Test
    void testStudentEmailDomainComparator() {
        Student s1 = new Student("1", "Zoe", "zoe@school.edu", 20);
        Student s2 = new Student("2", "Adam", "adam@school.edu", 21);
        Student s3 = new Student("3", "Mark", "mark@alpha.edu", 22);

        List<Student> list = new ArrayList<>(List.of(s1, s2, s3));
        list.sort(new StudentEmailDomainComparator());

        assertEquals("Mark", list.get(0).getName());
        assertEquals("Adam", list.get(1).getName());
        assertEquals("Zoe", list.get(2).getName());
    }
}