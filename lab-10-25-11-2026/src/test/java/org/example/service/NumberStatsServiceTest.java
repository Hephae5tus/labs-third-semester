package org.example.service;

import org.example.entity.LocaleNumberRecord;
import org.example.entity.NumberStats;
import org.example.exception.InvalidNumberRecordException;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NumberStatsServiceTest {

    private final NumberStatsService service = new NumberStatsService();

    @Test
    void calculatesSumAndAverage() {
        List<LocaleNumberRecord> records = List.of(
                new LocaleNumberRecord(Locale.US, "10", 10.0),
                new LocaleNumberRecord(Locale.US, "20", 20.0),
                new LocaleNumberRecord(Locale.US, "30", 30.0)
        );

        NumberStats stats = service.calculate(records);
        assertEquals(60.0, stats.getSum(), 1e-9);
        assertEquals(20.0, stats.getAverage(), 1e-9);
        assertEquals(3, stats.size());
    }

    @Test
    void rejectsEmpty() {
        assertThrows(InvalidNumberRecordException.class, () -> service.calculate(List.of()));
    }
}
