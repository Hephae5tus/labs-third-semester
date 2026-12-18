package org.example.service;

import org.example.entity.LocaleNumberRecord;
import org.example.exception.InvalidNumberRecordException;
import org.example.exception.NumberOutOfRangeException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LocaleNumberParserTest {

    private final LocaleNumberParser parser = new LocaleNumberParser();

    @Test
    void parsesUsAndRu() {
        LocaleNumberRecord us = parser.parse("en_US", "1,234.56");
        LocaleNumberRecord ru = parser.parse("ru_RU", "2 500,75");

        assertEquals(1234.56, us.getValue(), 1e-9);
        assertEquals(2500.75, ru.getValue(), 1e-9);
    }

    @Test
    void rejectsNonNumber() {
        assertThrows(InvalidNumberRecordException.class, () -> parser.parse("en_US", "abc"));
    }

    @Test
    void rejectsPartialParse() {
        assertThrows(InvalidNumberRecordException.class, () -> parser.parse("en_US", "12.5xyz"));
    }

    @Test
    void rejectsInfinityAsOutOfRange() {
        NumberOutOfRangeException ex = assertThrows(
                NumberOutOfRangeException.class,
                () -> parser.parse("en_US", "Infinity")
        );
        assertTrue(ex.getMessage().toLowerCase().contains("out of allowed range")
                || ex.getMessage().contains("Infinity")
                || ex.getMessage().contains("NaN"));
    }
}
