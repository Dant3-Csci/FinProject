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

    /**
     * Registers the student in the provided course.
     *  Updates the registered students, assignment scores and final scores of the course.
     * @param course the course to register for
     * @return true if registration is successful and otherwise false if the course is null or already registered
     */

    public boolean registerCourse(Course course) {

        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        return course.registerStudent(this);
    }

    /**
     * Removes the student from a registered course and removes the corresponding assignment scores and final score from the course in question
     * @param course the course being dropped
     * @return true if the course is successfully dropped and false otherwise
     */

    public boolean dropCourse(Course course) {

        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        int index = course.getRegisteredStudents().indexOf(this);

        if (index == -1) {
            return false;
        }

        registeredCourses.remove(course);

        course.getRegisteredStudents().remove(index);

        for (int i = 0; i < course.getAssignments().size(); i++) {

            Assignment assignment = course.getAssignments().get(i);
            assignment.getScores().remove(index);
        }

        course.getFinalScores().remove(index);

        return true;
    }

    /**
     * Returns a  string representing the studeny containing the student ID, student name and department name.
     * @return a simplified string representation of the student
     */

    public String toSimplifiedString() {
        return "Student{" + "studentId='" + studentId + '\'' + ", studentName='" + studentName + '\'' + ", departmentName='" + department.getDepartmentName() + '\'' + '}';
    }

    /**
     * Returns a string of the student containing their personal information, department and registered courses with their IDs, names and department names.
     * @return a string representation of the student
     */

    @Override
    public String toString() {

        String courses = "[";

        for (int i = 0; i < registeredCourses.size(); i++) {

            Course course = registeredCourses.get(i);

            courses += "Course{" + "course Id ='" + course.getCourseId() + '\'' + ", course name ='" + course.getCourseName() + '\'' + ", department name ='" + course.getDepartment().getDepartmentName() + '\'' + '}';

            if (i < registeredCourses.size() - 1) {
                courses += ", ";
            }
        }

        courses += "]";
        return "Student{" + "student Id =" + studentId + '\'' + ", student name =" + studentName + '\'' + ", gender =" + gender + ", address =" + address + ", department=" + department + ", registered courses=" + courses + '}';
    }
}
