package org.example.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CapitalizeWordsServiceTest {

    private final CapitalizeWordsService service = new CapitalizeWordsService();

    @Test
    void stringCapitalizesPureLetterWordsOnly() {
        assertEquals("Hello, World!!! Java Stream API: Test.",
                service.capitalizeWithString("hello, world!!! Java Stream API: test."));
    }

    @Test
    void leavesWordsWithDigitsUntouchedAsWholeTokens() {
        // "gamma42" is not a pure letter word — digits stay, surrounding pure words capitalize
        assertEquals("Alpha gamma42 Delta",
                service.capitalizeWithString("alpha gamma42 delta"));
    }

    @Test
    void streamMatchesString() {
        String text = "hello world!!! java-8 stream";
        assertEquals(service.capitalizeWithString(text), service.capitalizeWithStream(text));
    }
}
