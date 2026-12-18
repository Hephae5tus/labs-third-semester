package org.example.service;

import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Variant A, task 7: keep only letters and spaces; leave at least one space between letter runs.
 */
public class LetterOnlyTextService {

    private static final Pattern NON_LETTER_EXCEPT_SPACE = Pattern.compile("[^\\p{L}\\s]+");
    private static final Pattern MULTI_SPACE = Pattern.compile("\\s+");
    private static final Pattern LETTER_OR_SPACE = Pattern.compile("[\\p{L}\\s]");

    /**
     * Solution via {@link String} methods and regex.
     */
    public String cleanWithString(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        String withoutJunk = NON_LETTER_EXCEPT_SPACE.matcher(text).replaceAll(" ");
        return MULTI_SPACE.matcher(withoutJunk).replaceAll(" ").trim();
    }

    /**
     * Solution via {@link java.util.stream.Stream} and regex.
     */
    public String cleanWithStream(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        String withSpaces = text.codePoints()
                .map(cp -> LETTER_OR_SPACE.matcher(new String(Character.toChars(cp))).matches() ? cp : ' ')
                .mapToObj(cp -> new String(Character.toChars(cp)))
                .collect(Collectors.joining());
        return MULTI_SPACE.splitAsStream(withSpaces)
                .filter(part -> !part.isEmpty())
                .collect(Collectors.joining(" "));
    }
}
