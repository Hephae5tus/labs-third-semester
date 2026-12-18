package org.example.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sentence implements TextElement {

    private final List<Lexeme> lexemes;

    public Sentence(List<Lexeme> lexemes) {
        this.lexemes = List.copyOf(lexemes);
    }

    public List<Lexeme> getLexemes() {
        return Collections.unmodifiableList(lexemes);
    }

    public List<Word> getWords() {
        List<Word> words = new ArrayList<>();
        for (Lexeme lexeme : lexemes) {
            if (lexeme instanceof Word word) {
                words.add(word);
            }
        }
        return words;
    }

    @Override
    public String asText() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < lexemes.size(); i++) {
            Lexeme lexeme = lexemes.get(i);
            if (i > 0 && lexeme instanceof Word) {
                builder.append(' ');
            }
            builder.append(lexeme.asText());
        }
        return builder.toString();
    }

    @Override
    public String toString() {
        return asText();
    }
}
