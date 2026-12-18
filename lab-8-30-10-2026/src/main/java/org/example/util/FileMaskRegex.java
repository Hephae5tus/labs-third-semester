package org.example.util;

import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class FileMaskRegex {

    private FileMaskRegex() {
    }

    /**
     * Converts a file mask with {@code *} / {@code ?} into a regex (String API).
     */
    public static String toRegexWithString(String mask) {
        if (mask == null) {
            throw new IllegalArgumentException("Mask must not be null");
        }
        StringBuilder regex = new StringBuilder("^");
        for (int i = 0; i < mask.length(); i++) {
            appendMaskChar(regex, mask.charAt(i));
        }
        regex.append('$');
        return regex.toString();
    }

    /**
     * Converts a file mask with {@code *} / {@code ?} into a regex (Stream API).
     */
    public static String toRegexWithStream(String mask) {
        if (mask == null) {
            throw new IllegalArgumentException("Mask must not be null");
        }
        String body = IntStream.range(0, mask.length())
                .mapToObj(i -> maskToken(mask.charAt(i)))
                .collect(Collectors.joining());
        return "^" + body + "$";
    }

    public static Pattern compile(String mask, boolean useStreamBuilder) {
        String regex = useStreamBuilder ? toRegexWithStream(mask) : toRegexWithString(mask);
        return Pattern.compile(regex);
    }

    private static void appendMaskChar(StringBuilder regex, char c) {
        regex.append(maskToken(c));
    }

    private static String maskToken(char c) {
        return switch (c) {
            case '*' -> ".*";
            case '?' -> ".";
            case '.', '(', ')', '[', ']', '{', '}', '+', '^', '$', '|', '\\' -> "\\" + c;
            default -> Pattern.quote(String.valueOf(c));
        };
    }
}
