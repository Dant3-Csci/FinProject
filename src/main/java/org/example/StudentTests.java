package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the constructor, course registration, course removal and the strings of the Student class.
 */

public class StudentTests {

    private Department department = new Department("Computer Science");
    private Address address = new Address(123, "H3Z2Y7", Province.QC, "Montreal", "Sherbrooke");
    private Student student = new Student("ty carter", Gender.Male, address, department);
    private Course course = new Course("Programming", 3.0, department);

    /**
     * Tests that the constructor correctly produces the student's information.
     */

    @Test
    public void testStudentConstructor() {
        assertEquals("Ty Carter", student.getStudentName());
        assertEquals(Gender.Male, student.getGender());
        assertEquals(address, student.getAddress());
        assertEquals(department, student.getDepartment());
        assertTrue(student.getRegisteredCourses().isEmpty());
        assertTrue(student.getStudentId().matches("S[0-9]{6}"));
    }

    /**
     * Tests that different students receive unique Id
     */

    @Test
    public void testDifferentStudentIds() {
        Student student2 = new Student("John Smith", Gender.Male, address, department);
        assertNotEquals(student.getStudentId(), student2.getStudentId());
    }

    /**
     * Tests that a student can successfully register for a course
     */

    @Test
    public void testRegisterCourse() {
        assertTrue(student.registerCourse(course));
        assertTrue(student.getRegisteredCourses().contains(course));
        assertTrue(course.getRegisteredStudents().contains(student));
    }

    /**
     * Tests that a student cannot register for the same course twice
     */

    @Test
    public void testDuplicateRegistration() {
        student.registerCourse(course);

        assertFalse(student.registerCourse(course));
        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());
    }

    /**
     * Tests that a student can drop a registered course
     */

    @Test
    public void testDropCourse() {
        student.registerCourse(course);

        assertTrue(student.dropCourse(course));
        assertFalse(student.getRegisteredCourses().contains(course));
        assertFalse(course.getRegisteredStudents().contains(student));
    }

    /**
     * Tests that a student cannot drop a course they are not registered for in the first place
     */

    @Test
    public void testDropUnregisteredCourse() {
        assertFalse(student.dropCourse(course));
        assertTrue(student.getRegisteredCourses().isEmpty());
    }

    /**
     * Tests that the simplified string contains the student's ID, name and department name
     */

    @Test
    public void testToSimplifiedString() {
        String result = student.toSimplifiedString();

        assertTrue(result.contains(student.getStudentId()));
        assertTrue(result.contains("Ty Carter"));
        assertTrue(result.contains("Computer Science"));
    }

    /**
     * Tests that the full string has the student's information and registered course
     */

    @Test
    public void testToString() {
        student.registerCourse(course);

        String result = student.toString();

        assertTrue(result.contains(student.getStudentId()));
        assertTrue(result.contains("Ty Carter"));
        assertTrue(result.contains("Male"));
        assertTrue(result.contains("Programming"));
    }
}