package org.example.parser;

import org.example.entity.Text;
import org.example.entity.Word;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TextParserTest {

    private final TextParser parser = new TextParser();

    @Test
    void normalizesSpacesAndParsesWords() {
        Text text = parser.parse("Hello,\tworld!!!   Next   sentence.");
        List<Word> words = text.getWords();

        assertTrue(words.size() >= 4);
        assertEquals("Hello", words.get(0).asText());
        assertEquals("world", words.get(1).asText());
    }

    @Test
    void splitsParagraphs() {
        Text text = parser.parse("First paragraph. Still first.\n\nSecond paragraph.");
        assertEquals(2, text.getParagraphs().size());
    }
}
