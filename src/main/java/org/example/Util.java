package org.example;

public class Util {
    /**
     * Converts words in a string to title case by capitalizing the first letter and converting other letters to lowercase
     * @param str the string to convert
     * @return the capitalized string
     */
    public static String toTitleCase(String str) {

        if (str == null) {
            return null;
        }

        if (str.isBlank()) {
            return " ";
        }

        String[] words = str.trim().split(" + ");

        String result = " ";

        for (int i = 0; i < words.length; i++) {

            String word = words[i];

            result += word.substring(0, 1).toUpperCase()
                    + word.substring(1).toLowerCase();

            if (i < words.length - 1) {
                result += " ";
            }
        }
        return result;
    }
}
