package org.example.io;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.LocaleNumberRecord;
import org.example.exception.InvalidNumberRecordException;
import org.example.exception.NumberFileNotFoundException;
import org.example.exception.NumberProcessingException;
import org.example.service.LocaleNumberParser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LocaleNumberFileReader {

    private static final Logger LOGGER = LogManager.getLogger(LocaleNumberFileReader.class);

    private final LocaleNumberParser parser;

    public LocaleNumberFileReader(LocaleNumberParser parser) {
        this.parser = parser;
    }

    public List<LocaleNumberRecord> readFromClasspath(String resourceName) {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (in == null) {
                throw new NumberFileNotFoundException(resourceName);
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                return read(reader, resourceName);
            }
        } catch (OutOfMemoryError error) {
            throw new NumberProcessingException("Not enough memory while reading " + resourceName, error);
        } catch (IOException ex) {
            throw new NumberProcessingException("I/O error while reading resource " + resourceName, ex);
        }
    }

    public List<LocaleNumberRecord> readFromPath(Path path) {
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            return read(reader, path.toString());
        } catch (NoSuchFileException ex) {
            throw new NumberFileNotFoundException(path.toString(), ex);
        } catch (OutOfMemoryError error) {
            throw new NumberProcessingException("Not enough memory while reading " + path, error);
        } catch (IOException ex) {
            throw new NumberProcessingException("I/O error while reading file " + path, ex);
        }
    }

    private List<LocaleNumberRecord> read(BufferedReader reader, String source) throws IOException {
        List<LocaleNumberRecord> records = new ArrayList<>();
        Integer expectedCount = null;
        int lineNumber = 0;

        String line;
        while ((line = reader.readLine()) != null) {
            lineNumber++;
            String trimmed = line.trim();
            if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                continue;
            }

            if (trimmed.regionMatches(true, 0, "N=", 0, 2)) {
                expectedCount = parseExpectedCount(trimmed, lineNumber);
                continue;
            }

            records.add(parser.parseLine(trimmed, lineNumber));
        }

        if (expectedCount == null) {
            throw new InvalidNumberRecordException("Missing required N=<count> header in " + source);
        }
        if (records.size() != expectedCount) {
            throw new InvalidNumberRecordException(
                    "Expected " + expectedCount + " numbers but found " + records.size() + " in " + source);
        }

        LOGGER.info("Loaded {} number records from {}", records.size(), source);
        return records;
    }

    private int parseExpectedCount(String headerLine, int lineNumber) {
        String raw = headerLine.substring(2).trim();
        try {
            int count = Integer.parseInt(raw);
            if (count < 0) {
                throw new InvalidNumberRecordException("N must be non-negative at line " + lineNumber);
            }
            return count;
        } catch (NumberFormatException ex) {
            throw new InvalidNumberRecordException("Invalid N header at line " + lineNumber + ": " + headerLine, ex);
        }
    }
}
