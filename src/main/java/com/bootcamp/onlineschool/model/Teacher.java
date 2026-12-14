package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a teacher in the Online School system.
 */
public class Teacher extends User {
    private String department;
    private List<Course> coursesTaught;

    public Teacher(String id, String name, String email, String department) {
        super(id, name, email);
        setDepartment(department);
        this.coursesTaught = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be null or blank");
        }
        this.department = department.trim();
    }

    public boolean assignCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (coursesTaught.contains(course)) {
            return false;
        }
        return coursesTaught.add(course);
    }

    public boolean removeCourse(String courseId) {
        if (courseId == null || courseId.isBlank()) {
            return false;
        }
        return coursesTaught.removeIf(c -> c.getCourseId().equals(courseId.trim()));
    }

    public List<Course> getCoursesTaught() {
        return Collections.unmodifiableList(coursesTaught);
    }

    @Override
    public String toString() {
        return String.format("Teacher{id='%s', name='%s', email='%s', department='%s', courses=%d}",
                getId(), getName(), getEmail(), department, coursesTaught.size());
    }
}