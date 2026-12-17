package util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the title case conversion of the Util class
 */

class UtilTest {

    /**
     * Tests a lowercase string
     */

    @Test
    void testLowerCase() {
        assertEquals("Ty Carter", Util.toTitleCase("ty carter"));
    }

    /**
     * Tests an uppercase string
     */

    @Test
    void testUpperCase() {
        assertEquals("Computer Science", Util.toTitleCase("COMPUTER SCIENCE"));
    }

    /**
     * Tests a string containing mixed capitalization
     */

    @Test
    void testMixedCase() {
        assertEquals("Computer Science And Math", Util.toTitleCase("cOMPUTER sCIENCE AND math"));
    }

    /**
     * Tests an already formatted string
     */

    @Test
    void testAlreadyTitleCase() {
        assertEquals("Jon Wing", Util.toTitleCase("Jon Wing"));
    }

    /**
     * Tests one word
     */

    @Test
    void testSingleWord() {
        assertEquals("Mathematics", Util.toTitleCase("mathematics"));
    }

    /**
     * Tests a string with numbers.
     */

    @Test
    void testNumbers() {
        assertEquals("Programming 1", Util.toTitleCase("PROGRAMMING 1"));
    }

    /**
     * Tests a string with additional spaces
     */

    @Test
    void testExtraSpaces() {
        assertEquals("Computer Science", Util.toTitleCase("  computer   science  "));
    }

    /**
     * Tests an empty string
     */

    @Test
    void testEmptyString() {
        assertEquals("", Util.toTitleCase(""));
    }

    /**
     * Tests a string containing only spaces
     */

    @Test
    void testBlankString() {
        assertEquals("", Util.toTitleCase("   "));
    }

    /**
     * Tests a null string
     */

    @Test
    void testNullString() {
        assertNull(Util.toTitleCase(null));
    }
}