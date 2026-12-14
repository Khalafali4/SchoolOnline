package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TeacherTest {

    @Test
    void testTeacherCreationAndPolymorphism() {
        User teacher = new Teacher("TCH001", "Dr. Smith", "smith@school.edu", "Computer Science");
        User student = new Student("STU001", "Alice", "alice@school.edu", 20);

        assertEquals("Teacher", teacher.getRole());
        assertEquals("Student", student.getRole());
        assertEquals("Computer Science", ((Teacher) teacher).getDepartment());
    }

    @Test
    void testCourseAssignmentAndRemoval() {
        Teacher teacher = new Teacher("TCH001", "Dr. Smith", "smith@school.edu", "CS");
        Course java = new Course("CS101", "Java", 3);
        Course db = new Course("CS201", "Databases", 4);

        assertTrue(teacher.assignCourse(java));
        assertFalse(teacher.assignCourse(java));
        assertTrue(teacher.assignCourse(db));
        assertEquals(2, teacher.getCoursesTaught().size());

        assertTrue(teacher.removeCourse("CS101"));
        assertFalse(teacher.removeCourse("UNKNOWN"));
        assertEquals(1, teacher.getCoursesTaught().size());
    }
}