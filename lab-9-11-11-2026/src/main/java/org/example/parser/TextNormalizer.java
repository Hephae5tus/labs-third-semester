package org.example.parser;

import java.util.regex.Pattern;

public class TextNormalizer {

    private static final Pattern MULTI_WHITESPACE = Pattern.compile("[\\t ]+");

    /**
     * Replaces tabs and space sequences with a single space; trims lines.
     */
    public String normalize(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        String[] lines = raw.replace("\r\n", "\n").replace('\r', '\n').split("\n", -1);
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < lines.length; i++) {
            String line = MULTI_WHITESPACE.matcher(lines[i]).replaceAll(" ").trim();
            if (i > 0) {
                builder.append('\n');
            }
            builder.append(line);
        }
        return builder.toString();
    }
}
