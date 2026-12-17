package org.example;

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
     */

    public Assignment(String assignmentName, double weight) {

        this.assignmentId = String.format("A%02d", nextId);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();

        nextId++;
    }


    /**
     * Calculates the average score of all students for the assignment ignoring nulls
     * @return an average score or 0.0 if there are no valid scores
     */

    public double calcAssignmentAvg() {

        if (scores.isEmpty()) {
            return 0.0;
        }

        double sum = 0;
        int count = 0;

        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) != null) {
                sum += scores.get(i);
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return sum / count;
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