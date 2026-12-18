package org.example.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Text implements TextElement {

    private final List<Paragraph> paragraphs;

    public Text(List<Paragraph> paragraphs) {
        this.paragraphs = List.copyOf(paragraphs);
    }

    public List<Paragraph> getParagraphs() {
        return Collections.unmodifiableList(paragraphs);
    }

    public List<Word> getWords() {
        List<Word> words = new ArrayList<>();
        for (Paragraph paragraph : paragraphs) {
            words.addAll(paragraph.getWords());
        }
        return words;
    }

    @Override
    public String asText() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < paragraphs.size(); i++) {
            if (i > 0) {
                builder.append(System.lineSeparator());
            }
            builder.append(paragraphs.get(i).asText());
        }
        return builder.toString();
    }

    @Override
    public String toString() {
        return asText();
    }
}
