package org.example.io;

import org.example.entity.LocaleNumberRecord;
import org.example.exception.InvalidNumberRecordException;
import org.example.exception.NumberFileNotFoundException;
import org.example.service.LocaleNumberParser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LocaleNumberFileReaderTest {

    private final LocaleNumberFileReader reader = new LocaleNumberFileReader(new LocaleNumberParser());

    @Test
    void readsClasspathFile() {
        List<LocaleNumberRecord> records = reader.readFromClasspath("numbers.txt");
        assertEquals(5, records.size());
    }

    @Test
    void missingResource() {
        assertThrows(NumberFileNotFoundException.class,
                () -> reader.readFromClasspath("no-such-numbers.txt"));
    }

    @Test
    void missingFileOnDisk(@TempDir Path dir) {
        Path missing = dir.resolve("absent.txt");
        assertThrows(NumberFileNotFoundException.class, () -> reader.readFromPath(missing));
    }

    @Test
    void wrongCount(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("bad-count.txt");
        Files.writeString(file, """
                N=2
                en_US=1.0
                """);
        assertThrows(InvalidNumberRecordException.class, () -> reader.readFromPath(file));
    }

    @Test
    void invalidRecord(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("bad-record.txt");
        Files.writeString(file, """
                N=1
                not-a-record
                """);
        assertThrows(InvalidNumberRecordException.class, () -> reader.readFromPath(file));
    }
}
