package co.com.utils;

public class GenerateRamdomString {
    private static final String ALPHA_NUMERIC_STRING = ("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789").toLowerCase();

    public static String randomAlphaNumeric(int count) {
        StringBuilder builder = new StringBuilder();
        while (count-- != 0) {
            int character = (int) (Math.random() * ALPHA_NUMERIC_STRING.length());
            builder.append(ALPHA_NUMERIC_STRING.charAt(character));
        }
        return builder.toString() + "@test.com";
    }

    public static String userName(int count) {
        StringBuilder builder = new StringBuilder();
        while (count-- != 0) {
            int character = (int) (Math.random() * ALPHA_NUMERIC_STRING.length());
            builder.append(ALPHA_NUMERIC_STRING.charAt(character));
        }
        return builder.toString() + ".test";
    }
}
