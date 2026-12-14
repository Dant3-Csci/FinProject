import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;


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
}
