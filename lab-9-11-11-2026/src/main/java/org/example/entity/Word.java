package org.example.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Word implements Lexeme {

    private final List<Symbol> symbols;

    public Word(List<Symbol> symbols) {
        if (symbols == null || symbols.isEmpty()) {
            throw new IllegalArgumentException("Word must contain at least one symbol");
        }
        this.symbols = List.copyOf(symbols);
    }

    public static Word of(String raw) {
        List<Symbol> symbols = new ArrayList<>();
        for (char c : raw.toCharArray()) {
            symbols.add(new Symbol(c));
        }
        return new Word(symbols);
    }

    public List<Symbol> getSymbols() {
        return Collections.unmodifiableList(symbols);
    }

    public int letterCount() {
        int count = 0;
        for (Symbol symbol : symbols) {
            if (symbol.isLetter()) {
                count++;
            }
        }
        return count;
    }

    public int vowelCount() {
        int count = 0;
        for (Symbol symbol : symbols) {
            if (symbol.isVowel()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Vowel share = vowels / letters. Words without letters get {@code 0}.
     */
    public double vowelRatio() {
        int letters = letterCount();
        if (letters == 0) {
            return 0.0;
        }
        return (double) vowelCount() / letters;
    }

    @Override
    public String asText() {
        StringBuilder builder = new StringBuilder(symbols.size());
        for (Symbol symbol : symbols) {
            builder.append(symbol.getValue());
        }
        return builder.toString();
    }

    @Override
    public String toString() {
        return asText();
    }
}
