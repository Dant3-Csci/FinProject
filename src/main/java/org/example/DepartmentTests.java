package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the constructor and name validation of the Department class.
 */

public class DepartmentTests {

    /**
     * Tests that the constructor correctly creates the department name and ID.
     */

    @Test
    public void testValidConstructor() {
        Department d = new Department("computer science");

        assertEquals("Computer Science", d.getDepartmentName());
        assertNotNull(d.getDepartmentId());
        assertTrue(d.getDepartmentId().matches("D[0-9]{2}"));
    }

    /**
     * Tests that an invalid department name will result in null fields
     */

    @Test
    public void testInvalidConstructor() {
        Department d = new Department("Physics123");

        assertNull(d.getDepartmentName());
        assertNull(d.getDepartmentId());
    }

    /**
     * Tests that different departments receive unique Id numbers
     */

    @Test
    public void testDifferentDepartmentIds() {
        Department d1 = new Department("Mathematics");
        Department d2 = new Department("Chemistry");

        assertNotEquals(d1.getDepartmentId(), d2.getDepartmentId());
    }

    /**
     * Tests that department names containing only letters and spaces are valid
     */

    @Test
    public void testValidDepartmentName() {
        assertTrue(Department.isDepartmentNameValid("Mathematics"));
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
    }

    /**
     * Tests that department names containing numbers, special keys or no letters are seen as invalid
     */

    @Test
    public void testInvalidDepartmentName() {
        assertFalse(Department.isDepartmentNameValid("Math123"));
        assertFalse(Department.isDepartmentNameValid("Science!"));
        assertFalse(Department.isDepartmentNameValid(""));
        assertFalse(Department.isDepartmentNameValid("   "));
        assertFalse(Department.isDepartmentNameValid(null));
    }
}