package org.example.parser;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TextNormalizerTest {

    @Test
    void collapsesTabsAndSpaces() {
        TextNormalizer normalizer = new TextNormalizer();
        assertEquals("a b c", normalizer.normalize("a\t\tb   c"));
    }
}
