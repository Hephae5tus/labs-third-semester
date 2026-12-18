package org.example.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WordTest {

    @Test
    void vowelRatio() {
        Word code = Word.of("code");
        assertEquals(2, code.vowelCount());
        assertEquals(4, code.letterCount());
        assertEquals(0.5, code.vowelRatio(), 1e-9);
    }

    @Test
    void noVowels() {
        Word rhythm = Word.of("rhythm");
        // y counted as vowel in this lab model
        assertEquals(1, rhythm.vowelCount());
    }
}
