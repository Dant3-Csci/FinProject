package org.example;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

/**
 *Represents a Canadian address containing a street num, street name, city, province and postal code
 * Ensures postal codes follow required format
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode

public class Address {
    private int streetNum;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    /**
     * A method to check if the postal code is valid (whether it follows CDCD format)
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

    /**
     *Constructs address using provided information.
     * @param streetNum the street number
     * @param postalCode the six character code
     * @param province the Canadian province in questio
     * @param city the city name
     * @param street the street name
     */

    public Address(int streetNum, String postalCode, Province province, String city, String street) {

        if (isPostalCodeValid(postalCode)) {

            this.streetNum = streetNum;
            this.postalCode = postalCode.toUpperCase();
            this.province = province;
            this.city = city;
            this.street = street;
        } else {
            this.streetNum = 0;
            this.postalCode = null;
            this.province = null;
            this.city = null;
            this.street = null;
        }
    }

    /**
     * Updates postal code if valid (converts to uppercase)
     * @param postalCode the new postal code
     */
    public void setPostalCode(String postalCode) {

        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}
