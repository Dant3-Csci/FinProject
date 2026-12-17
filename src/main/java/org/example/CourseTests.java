package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the constructor, student registration, assignment management and average calculations four the course
 */

public class CourseTests {

    private Department department = new Department("Computer Science");
    private Address address = new Address(123, "H3Z2Y7", Province.QC, "Montreal", "Sherbrooke");
    private Student student = new Student("Ty Carter", Gender.Male, address, department);
    private Course course = new Course("Programming", 3.0, department);

    /**
     * Tests that the constructor correctly initializes the course information and empty lists
     */

    @Test
    public void testCourseConstructor() {
        assertEquals("Programming", course.getCourseName());
        assertEquals(3.0, course.getCredits());
        assertEquals(department, course.getDepartment());
        assertTrue(course.getAssignments().isEmpty());
        assertTrue(course.getRegisteredStudents().isEmpty());
        assertTrue(course.getCourseId().matches("C-D[0-9]{2}-[0-9]{2}"));
    }

    /**
     * Tests that an assignment can be added to a course
     */

    @Test
    public void testAddAssignment() {
        assertTrue(course.addAssignment("Midterm", 40.0));

        assertEquals(1, course.getAssignments().size());
        assertEquals("Midterm", course.getAssignments().get(0).getAssignmentName());
        assertEquals(40.0, course.getAssignments().get(0).getWeight());
    }

    /**
     * Tests that assignment weights totaling 100 percent are vcorrect
     */

    @Test
    public void testValidAssignmentWeight() {
        course.addAssignment("Midterm", 40.0);
        course.addAssignment("Final Exam", 60.0);

        assertTrue(course.isAssignmentWeightValid());
    }

    /**
     * Tests that assignment weights below or above 100 percent are invalid
     */

    @Test
    public void testInvalidAssignmentWeight() {
        course.addAssignment("Midterm", 40.0);
        course.addAssignment("Quiz", 20.0);

        assertFalse(course.isAssignmentWeightValid());

        course.addAssignment("Final Exam", 50.0);

        assertFalse(course.isAssignmentWeightValid());
    }

    /**
     * Tests that a student can successfully register and receive an empty assignment score
     */

    @Test
    public void testRegisterStudent() {
        course.addAssignment("Midterm", 100.0);

        assertTrue(course.registerStudent(student));
        assertTrue(course.getRegisteredStudents().contains(student));
        assertTrue(student.getRegisteredCourses().contains(course));
        assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    /**
     * Tests that the same student cannot register for a course twice
     */

    @Test
    public void testDuplicateRegistration() {
        course.registerStudent(student);

        assertFalse(course.registerStudent(student));
        assertEquals(1, course.getRegisteredStudents().size());
    }

    /**
     * Tests that a student's weighted average is calculated correctly
     */

    @Test
    public void testCalcStudentsAverage() {
        course.addAssignment("Midterm", 40.0);
        course.addAssignment("Final Exam", 60.0);

        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        int[] averages = course.calcStudentsAverage();

        assertEquals(86, averages[0]);
    }

    /**
     * Tests that an assignment added after registration provides a null score for the existing student.
     */

    @Test
    public void testAssignmentAfterRegistration() {
        course.registerStudent(student);
        course.addAssignment("Quiz", 20.0);

        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    /**
     * Tests that the simplified string contains the course Id, name and department
     */

    @Test
    public void testToSimplifiedString() {
        String result = course.toSimplifiedString();

        assertTrue(result.contains(course.getCourseId()));
        assertTrue(result.contains("Programming"));
        assertTrue(result.contains("Computer Science"));
    }

    /**
     * Tests that the full string representation contains the course, assignment and student info.
     */

    @Test
    public void testToString() {
        course.addAssignment("Midterm", 100.0);
        course.registerStudent(student);

        String result = course.toString();

        assertTrue(result.contains("Programming"));
        assertTrue(result.contains("Midterm"));
        assertTrue(result.contains("Ty Carter"));
    }
}