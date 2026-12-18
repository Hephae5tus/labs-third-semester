package org.example.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileMaskRegexTest {

    @Test
    void stringAndStreamBuildersProduceEquivalentPatterns() {
        String mask = "lab-?-*.java";
        assertTrue(FileMaskRegex.compile(mask, false).matcher("lab-8-main.java").matches());
        assertTrue(FileMaskRegex.compile(mask, true).matcher("lab-8-main.java").matches());
        assertEquals(
                FileMaskRegex.compile(mask, false).matcher("x").matches(),
                FileMaskRegex.compile(mask, true).matcher("x").matches()
        );
    }
}
