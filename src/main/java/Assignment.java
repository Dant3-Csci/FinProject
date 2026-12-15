import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


/**
 * Represents an assignment with an automatically generated ID,
 * an assignment name, a weight and a list of student scores.
 */

@Getter
@ToString

public class Assignment {

    private String assignmentId;
    private String assignmentName;
    private double weight;

    @ToString.Exclude
    private List<Integer> scores;

    @Getter
    private static int nextId = 1;

    /**
     * Constructor for assignment based on weight, score, name and Id
     * @param assignmentName the name of the assignment
     * @param weight the percentage weight of the assignment
     * @param numberOfStudents the number of students in the assignment
     */

    public Assignment(String assignmentName, double weight,
                      int numberOfStudents) {

        this.assignmentId = String.format("A%02d", nextId);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();

        nextId++;

        for (int i = 0; i < numberOfStudents; i++) {
            scores.add(0);
        }
    }

    /**
     * Calculates the average score of all student for the assignment
     * @return the average score, or 0.0 if the list is empty
     */

    public double calcAssignmentAvg() {

        if (scores.isEmpty()) {
            return 0.0;
        }

        double sum = 0;

        for (int i = 0; i < scores.size(); i++) {
            sum += scores.get(i);
        }

        return sum / scores.size();
    }

    /**
     * Generates a random score for each student according to the specified score distribution.
     * Replaces all previously stored scores
     */

    public void generateRandomScore() {

        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {

            int number = random.nextInt(11);
            int score;

            if (number == 0) {
                score = random.nextInt(60);
            } else if (number <= 2) {
                score = random.nextInt(10) + 60;
            } else if (number <= 4) {
                score = random.nextInt(10) + 70;
            } else if (number <= 8) {
                score = random.nextInt(10) + 80;
            } else {
                score = random.nextInt(11) + 90;
            }

            scores.set(i, score);
        }
    }
}
