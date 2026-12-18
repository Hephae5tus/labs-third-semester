package org.example.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Paragraph implements TextElement {

    private final List<Sentence> sentences;

    public Paragraph(List<Sentence> sentences) {
        this.sentences = List.copyOf(sentences);
    }

    public List<Sentence> getSentences() {
        return Collections.unmodifiableList(sentences);
    }

    public List<Word> getWords() {
        List<Word> words = new ArrayList<>();
        for (Sentence sentence : sentences) {
            words.addAll(sentence.getWords());
        }
        return words;
    }

    @Override
    public String asText() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < sentences.size(); i++) {
            if (i > 0) {
                builder.append(' ');
            }
            builder.append(sentences.get(i).asText());
        }
        return builder.toString();
    }

    @Override
    public String toString() {
        return asText();
    }
}
