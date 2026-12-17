package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import util.Util;

/**
 * Represents a department with an automatically generated department ID and a validated department name.
 */
@Getter
@ToString
@EqualsAndHashCode

public class Department {

    private String departmentId;
    private String departmentName;

    @Getter
    private static int nextId = 1;

    /**
     * Checks whether a department name contains only letters and spaces.
     * @param departmentName the department name to validate
     * @return true if the department name is valid, false otherwise
     */
    public static boolean isDepartmentNameValid(String departmentName) {

        if (departmentName == null || departmentName.isBlank()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {

            char c = departmentName.charAt(i);

            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }

    /**
     * Department class constructor.
     * If name is valid, department ID is generated. Otherwise, both fields are set to null
     * @param departmentName the name of the department
     */

    public Department(String departmentName) {

        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId);
            this.departmentName = Util.toTitleCase(departmentName);
            nextId++;

        } else {

            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * Updates the department name if the provided name is valid. If invalid, the current department name remains unchanged
     * @param departmentName the new department name
     */
    public void setDepartmentName(String departmentName) {

        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = departmentName;
        }
    }
}
