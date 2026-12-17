package org.example;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Student {

    @EqualsAndHashCode.Include
    @Setter(AccessLevel.NONE)
    private String studentId;

    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;

    @Setter(AccessLevel.NONE)
    private List<Course> registeredCourses;

    @Getter
    private static int nextId = 1;

    /**
     * Constructor for a student. Automatically generates a student ID and creates an empty list of registered courses.
     * @param studentName the name of the student
     * @param gender the gender of the student
     * @param address the address of the student
     * @param department the department of the student
     */

    public Student(String studentName, Gender gender, Address address, Department department) {

        this.studentId = String.format("S%06d", nextId);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();

        nextId++;
    }
    /**
     * Updates the student's name in title case.
     * @param studentName the new student name
     */

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }
}
