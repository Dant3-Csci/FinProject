import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

@Getter
@Setter
@ToString
@EqualsAndHashCode

public class Address {
    private int streetNum;
    private String street;
    private String city;
    private String province;
    private String portalCode;

    /**
     * A method to check if the postal code is valid, via boolean true or false
     * @param postalCode the postal code in question
     * @return whether the code is valid (true or false)
     */
    public static boolean isPostalCodeValid(String postalCode) {

        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {

            char c = postalCode.charAt(i);

            if (i % 2 == 0) {

                if (Character.isLetter(c)) {
                    return false;
                }

            } else {
                    if (Character.isDigit(c)) {
                        return false;
                    }
                }
            }
        return false;
    }
}
