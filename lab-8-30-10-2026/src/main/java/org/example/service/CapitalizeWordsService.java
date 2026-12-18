package org.example.service;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Variant A, task 19: capitalize words that contain only alphabetic characters.
 */
public class CapitalizeWordsService {

    /**
     * Whole word of letters only (not glued to digits / other letters beyond the run).
     */
    private static final Pattern PURE_LETTER_WORD =
            Pattern.compile("(?<![\\p{L}\\p{N}])(\\p{L}+)(?![\\p{L}\\p{N}])");
    private static final Pattern TOKEN =
            Pattern.compile("((?<![\\p{L}\\p{N}])\\p{L}+(?![\\p{L}\\p{N}]))|([\\s\\S])");

    /**
     * Solution via {@link String}/{@link Matcher} and regex.
     */
    public String capitalizeWithString(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        Matcher matcher = PURE_LETTER_WORD.matcher(text);
        StringBuffer result = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(result, Matcher.quoteReplacement(capitalizeWord(matcher.group(1))));
        }
        matcher.appendTail(result);
        return result.toString();
    }

    /**
     * Solution via {@link java.util.stream.Stream} and regex.
     */
    public String capitalizeWithStream(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        return TOKEN.matcher(text)
                .results()
                .map(this::mapToken)
                .collect(Collectors.joining());
    }

    private String mapToken(MatchResult match) {
        if (match.group(1) != null) {
            return capitalizeWord(match.group(1));
        }
        return match.group(2);
    }

    private String capitalizeWord(String word) {
        if (word.isEmpty()) {
            return word;
        }
        return Character.toUpperCase(word.charAt(0)) + word.substring(1);
    }
}
