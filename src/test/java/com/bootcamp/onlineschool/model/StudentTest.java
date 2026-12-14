package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu");
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());
        
        Student invalidStudent = new Student("STU002", "Jane Doe", "invalid-email");
        assertFalse(invalidStudent.isValidEmail());
    }
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }
    
    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu");
        Student student3 = new Student("STU002", "John Doe", "john@school.edu");
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }
    @Test
void testAgeValidationAndBounds() {
    Student s16 = new Student("S1", "Min Age", "min@school.edu", 16);
    Student s50 = new Student("S2", "Mid Age", "mid@school.edu", 50);
    Student s100 = new Student("S3", "Max Age", "max@school.edu", 100);

    assertEquals(16, s16.getAge());
    assertEquals(50, s50.getAge());
    assertEquals(100, s100.getAge());
    assertTrue(s50.toString().contains("age=50"));

    s50.setAge(25);
    assertEquals(25, s50.getAge());

    assertThrows(IllegalArgumentException.class, () -> new Student("S4", "Young", "y@school.edu", 15));
    assertThrows(IllegalArgumentException.class, () -> new Student("S5", "Old", "o@school.edu", 101));
    assertThrows(IllegalArgumentException.class, () -> s50.setAge(-5));
}

@Test
void testSchoolEduEmailValidation() {
    Student valid1 = new Student("S1", "Student", "student@school.edu", 20);
    Student valid2 = new Student("S2", "John", "john.doe@school.edu", 21);
    Student invalid1 = new Student("S3", "Gmail", "student@gmail.com", 20);
    Student invalid2 = new Student("S4", "DotCom", "student@school.com", 20);
    Student invalid3 = new Student("S5", "Bad", "invalid", 20);

    assertTrue(valid1.isValidEmail());
    assertTrue(valid2.isValidEmail());
    assertFalse(invalid1.isValidEmail());
    assertFalse(invalid2.isValidEmail());
    assertFalse(invalid3.isValidEmail());
}

@Test
void testCourseEnrollmentAndCredits() {
    Student student = new Student("STU01", "Alice", "alice@school.edu", 20);
    Course c1 = new Course("CS101", "Java", 3);
    Course c2 = new Course("MATH101", "Calculus", 4);

    assertTrue(student.enrollInCourse(c1));
    assertFalse(student.enrollInCourse(c1));
    assertTrue(student.enrollInCourse(c2));
    assertEquals(7, student.getTotalCredits());

    assertTrue(student.dropCourse("CS101"));
    assertFalse(student.dropCourse("NON_EXISTENT"));
    assertEquals(4, student.getTotalCredits());
}

@Test
void testCalculateWeightedGpa() {
    Student student = new Student("STU01", "Alice", "alice@school.edu", 20);
    Course c1 = new Course("CS101", "Java", 4);
    Course c2 = new Course("HIST101", "History", 2);

    double gpa = student.calculateGpa(java.util.Map.of(c1, "A", c2, "B"));
    assertEquals(3.67, gpa, 0.01);
    assertEquals(3.67, student.getGpa(), 0.01);

    assertEquals(4.0, student.calculateGpa(java.util.Map.of(c1, "A", c2, "A")), 0.001);
    assertEquals(0.0, student.calculateGpa(java.util.Map.of()), 0.001);
    assertThrows(IllegalArgumentException.class,
            () -> student.calculateGpa(java.util.Map.of(c1, "Z")));
}
}
