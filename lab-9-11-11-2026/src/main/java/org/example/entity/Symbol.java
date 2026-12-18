package org.example.entity;

public class Symbol implements TextElement {

    private static final String VOWELS = "aeiouyаеёиоуыэюя";

    private final char value;

    public Symbol(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    public boolean isLetter() {
        return Character.isLetter(value);
    }

    public boolean isVowel() {
        return isLetter() && VOWELS.indexOf(Character.toLowerCase(value)) >= 0;
    }

    public boolean isConsonant() {
        return isLetter() && !isVowel();
    }

    public boolean isPunctuation() {
        return !Character.isLetterOrDigit(value) && !Character.isWhitespace(value);
    }

    @Override
    public String asText() {
        return String.valueOf(value);
    }

    @Override
    public String toString() {
        return asText();
    }
}
