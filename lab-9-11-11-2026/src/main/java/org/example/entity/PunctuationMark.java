package org.example.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PunctuationMark implements Lexeme {

    private final List<Symbol> symbols;

    public PunctuationMark(List<Symbol> symbols) {
        if (symbols == null || symbols.isEmpty()) {
            throw new IllegalArgumentException("Punctuation must contain at least one symbol");
        }
        this.symbols = List.copyOf(symbols);
    }

    public static PunctuationMark of(String raw) {
        List<Symbol> symbols = new ArrayList<>();
        for (char c : raw.toCharArray()) {
            symbols.add(new Symbol(c));
        }
        return new PunctuationMark(symbols);
    }

    public List<Symbol> getSymbols() {
        return Collections.unmodifiableList(symbols);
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
