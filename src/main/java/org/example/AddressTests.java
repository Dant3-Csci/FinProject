package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the constructor and postal code validation of Address class
 */

public class AddressTests {

    /**
     * Tests that the constructor correctly initializes an address with valid postal code
     */

    @Test
    public void testValidConstructor() {
        Address a = new Address(123, "H3Z2Y7", Province.QC, "Montreal", "Sherbrooke");

        assertEquals(123, a.getStreetNum());
        assertEquals("H3Z2Y7", a.getPostalCode());
        assertEquals(Province.QC, a.getProvince());
        assertEquals("Montreal", a.getCity());
        assertEquals("Sherbrooke", a.getStreet());
    }

    /**
     * Tests that an invalid postal code leaves all address fields at default values
     */

    @Test
    public void testInvalidConstructor() {
        Address a = new Address(123, "123456", Province.QC, "Montreal", "Sherbrooke");

        assertEquals(0, a.getStreetNum());
        assertNull(a.getPostalCode());
        assertNull(a.getProvince());
        assertNull(a.getCity());
        assertNull(a.getStreet());
    }

    /**
     * Tests that postal codes with alternating letters and digits are still valid
     */

    @Test
    public void testValidPostalCode() {
        assertTrue(Address.isPostalCodeValid("A1B2C3"));
        assertTrue(Address.isPostalCodeValid("H3Z2Y7"));
        assertTrue(Address.isPostalCodeValid("h3z2y7"));
    }

    /**
     * Tests that incorrectly formatted postal codes are to be rejected
     */

    @Test
    public void testInvalidPostalCode() {
        assertFalse(Address.isPostalCodeValid("123456"));
        assertFalse(Address.isPostalCodeValid("ABCDEF"));
        assertFalse(Address.isPostalCodeValid("1A2B3C"));
        assertFalse(Address.isPostalCodeValid("A1B2C!"));
    }

    /**
     * Tests that null, empty or incorrectly sized postal codes are rejected
     */

    @Test
    public void testInvalidPostalCodeLength() {
        assertFalse(Address.isPostalCodeValid(null));
        assertFalse(Address.isPostalCodeValid(""));
        assertFalse(Address.isPostalCodeValid("A1B2C"));
        assertFalse(Address.isPostalCodeValid("A1B2C34"));
        assertFalse(Address.isPostalCodeValid("A1B 2C3"));
    }
}