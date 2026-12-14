package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    void testValidCourseCreation() {
        Course course = new Course("CS101", "Intro to Java", 3);
        assertEquals("CS101", course.getCourseId());
        assertEquals("Intro to Java", course.getName());
        assertEquals(3, course.getCredits());
    }

    @Test
    void testInvalidCourseFields() {
        assertThrows(IllegalArgumentException.class, () -> new Course("", "Java", 3));
        assertThrows(IllegalArgumentException.class, () -> new Course("CS101", null, 3));
        assertThrows(IllegalArgumentException.class, () -> new Course("CS101", "Java", 0));
        assertThrows(IllegalArgumentException.class, () -> new Course("CS101", "Java", -2));
    }

    @Test
    void testCourseEqualityAndToString() {
        Course c1 = new Course("CS101", "Intro to Java", 3);
        Course c2 = new Course("CS101", "Java Programming", 4);
        Course c3 = new Course("CS102", "Data Structures", 3);

        assertEquals(c1, c2);
        assertEquals(c1.hashCode(), c2.hashCode());
        assertNotEquals(c1, c3);
        assertTrue(c1.toString().contains("CS101"));
    }
}