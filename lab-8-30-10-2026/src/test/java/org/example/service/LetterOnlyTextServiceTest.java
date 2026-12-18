package org.example.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LetterOnlyTextServiceTest {

    private final LetterOnlyTextService service = new LetterOnlyTextService();

    @Test
    void stringRemovesNonLettersAndKeepsSpaces() {
        assertEquals("Hello world Java Stream API test",
                service.cleanWithString("Hello, world!!! Java-8 & Stream API: test123."));
    }

    @Test
    void streamMatchesString() {
        String text = "alpha beta, gamma42 delta. (привет) мир---код.";
        assertEquals(service.cleanWithString(text), service.cleanWithStream(text));
    }

    @Test
    void collapsesSpacesBetweenLetterRuns() {
        assertEquals("ab cd", service.cleanWithString("ab@@@cd"));
        assertEquals("ab cd", service.cleanWithStream("ab@@@cd"));
    }
}
