package org.example.service;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileMaskServiceTest {

    private final FileMaskService service = new FileMaskService();

    @Test
    void stringMaskWildcards() {
        assertTrue(service.matchesWithString("report.pdf", "*.pdf"));
        assertTrue(service.matchesWithString("a.java", "?.java"));
        assertTrue(service.matchesWithString("lab-8-main.java", "lab-?-*.java"));
        assertFalse(service.matchesWithString("readme.md", "*.java"));
        assertFalse(service.matchesWithString("ab.java", "?.java"));
    }

    @Test
    void streamMatchesString() {
        assertEquals(
                service.matchesWithString("photo12.png", "photo*.png"),
                service.matchesWithStream("photo12.png", "photo*.png")
        );
        assertTrue(service.matchesWithStream("photo12.png", "photo*.png"));
        assertTrue(service.matchesWithStream("a.java", "?.java"));
    }

    @Test
    void filterList() {
        List<String> filtered = service.filterWithStream(
                List.of("Main.java", "Test.java", "notes.txt"),
                "*.java"
        );
        assertEquals(List.of("Main.java", "Test.java"), filtered);
    }
}
