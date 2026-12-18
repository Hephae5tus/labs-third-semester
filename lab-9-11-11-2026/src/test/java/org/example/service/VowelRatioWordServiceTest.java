package org.example.service;

import org.example.entity.Text;
import org.example.entity.Word;
import org.example.parser.TextParser;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VowelRatioWordServiceTest {

    private final TextParser parser = new TextParser();
    private final VowelRatioWordService service = new VowelRatioWordService();

    @Test
    void sortsByAscendingVowelRatio() {
        Text text = parser.parse("Sky. Area. Code.");
        List<Word> sorted = service.sortByVowelRatioAscending(text);

        assertEquals(3, sorted.size());
        assertTrue(sorted.get(0).vowelRatio() <= sorted.get(1).vowelRatio());
        assertTrue(sorted.get(1).vowelRatio() <= sorted.get(2).vowelRatio());
        assertEquals("Sky", sorted.get(0).asText());
        assertEquals("Code", sorted.get(1).asText());
        assertEquals("Area", sorted.get(2).asText());
    }

    @Test
    void formatReportContainsRatios() {
        Text text = parser.parse("Code.");
        String report = service.formatReport(service.sortByVowelRatioAscending(text));
        assertTrue(report.contains("Code"));
        assertTrue(report.contains("ratio="));
    }
}
