import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Represents a department with an automatically generated
 * department ID and a validated department name.
 */
@Getter
@ToString
@EqualsAndHashCode

public class Department {

    private String departmentId;
    private String departmentName;

    @Getter
    private static int nextId = 1;
}
