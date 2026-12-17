package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;


@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class Course {

    @EqualsAndHashCode.Include
    private String courseId;

    @Setter
    private String courseName;

    @Setter
    private double credits;

    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    @Getter
    private static int nextId = 1;

    /**
     * Constructor for a course with the provided information, automatically generates a course ID and creates empty lists for assignments, students and final scores
     * @param courseName the name of the course
     * @param credits the number of credits of the course
     * @param department the department offering the course
     */

    public Course(String courseName, double credits, Department department) {

        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId);

        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;

        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();

        nextId++;
    }

    /**
     * Updates the course name in title case.
     * @param courseName the new course name
     */

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Checks whether the total weight of all assignment is = to 100%
     * @return true if the total weight is 100, otherwise false
     */

    public boolean isAssignmentWeightValid() {

        double totalWeight = 0;

        for (int i = 0; i < assignments.size(); i++) {
            totalWeight += assignments.get(i).getWeight();
        }

        return Math.abs(totalWeight - 100) < 0.000001;
    }

    /**
     * Registers a student in the course and adds the course to the student's list of registered courses.
     * @param student the student to register
     * @return true if registration is successful, false if the student is null or already registered
     */

    public boolean registerStudent(Student student) {

        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        student.getRegisteredCourses().add(this);

        for (int i = 0; i < assignments.size(); i++) {
            assignments.get(i).getScores().add(null);
        }

        finalScores.add(null);

        return true;
    }

    /**
     * Calculates the weighted average of each registered student using their assignment scores and weights.
     * @return an array containing each student's rounded weighted average, or -1 for an incomplete grade
     */

    public int[] calcStudentsAverage() {

        int[] averages = new int[registeredStudents.size()];

        boolean validWeights = isAssignmentWeightValid();

        for (int i = 0; i < registeredStudents.size(); i++) {

            double total = 0;
            boolean complete = validWeights;

            for (int j = 0; j < assignments.size(); j++) {

                Assignment assignment = assignments.get(j);

                Integer score = assignment.getScores().get(i);

                if (score == null) {
                    complete = false;
                    break;
                }

                total += score * assignment.getWeight() / 100;
            }

            if (complete) {
                averages[i] = (int) Math.round(total);

            } else {

                averages[i] = -1;
            }
        }
        return averages;
    }

    /**
     * Adds a new assignment to the course and initializes a null score for each registered student.
     * @param assignmentName the name of the assignment
     * @param weight the percentage weight of the assignment
     * @return true after assignment is added
     */

    public boolean addAssignment(String assignmentName, double weight) {

        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
            finalScores.set(i, null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * Generates random scores for every assignment and calculates the final score of each student.
     */

    public void generateScores() {

        for (int i = 0; i < assignments.size(); i++) {
            assignments.get(i).generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < averages.length; i++) {

            if (averages[i] == -1) {
                finalScores.set(i, null);

            } else {

                finalScores.set(i, averages[i]);
            }
        }
    }


    /**
     * Displays the course name, course ID, student names, assignment scores, final scores and assignment averages
     */

    public void displayScores() {

        System.out.printf("Course: %s(%s)%n", courseName, courseId);
        System.out.printf("%-25s", "");

        for (int i = 0; i < assignments.size(); i++) {
            System.out.printf("%15s", assignments.get(i).getAssignmentName());
        }

        System.out.printf("%15s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {

            System.out.printf("%-25s", registeredStudents.get(i).getStudentName());

            for (int j = 0; j < assignments.size(); j++) {

                Integer score = assignments.get(j).getScores().get(i);

                if (score == null) {
                    System.out.printf("%15s", "-");

                } else {

                    System.out.printf("%15d", score);
                }
            }

            if (finalScores.get(i) == null) {
                System.out.printf("%15s%n", "-");

            } else {

                System.out.printf("%15d%n", finalScores.get(i));
            }
        }

        System.out.printf("%-25s", "Average");

        for (int i = 0; i < assignments.size(); i++) {

            double average = assignments.get(i).calcAssignmentAvg();
            System.out.printf("%15.0f", average);
        }
        System.out.println();
    }

    /**
     * Returns a string representing the course containing ID, name, credits and department name.
     * @return a simplified string representation of the course
     */

    public String toSimplifiedString() {

        return "Course" + "courseId =" + courseId + '\'' + ", course Name = " + courseName + '\'' + ", credits =" + credits + ", department Name=" + department.getDepartmentName() + '\'';
    }

    /**
     * Returns a string representing the course containing its information, assignments, registered students and validity of assignment weight.
     * @return a string representation of the course
     */

    @Override
    public String toString() {

        String students = "[";

        for (int i = 0; i < registeredStudents.size(); i++) {

            students += registeredStudents.get(i).toString();

            if (i < registeredStudents.size() - 1) {
                students += ", ";
            }
        }
        students += "]";
        return "Course" + "courseId =" + courseId + '\'' + ", course name ='" + courseName + '\'' + ", credits =" + credits + ", department name='" + department.getDepartmentName() + '\'' + ", assignments =" + assignments + ", registered students=" + students + "\n Assignment weight valid: " + isAssignmentWeightValid();
    }
}
