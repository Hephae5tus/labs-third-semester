package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.LocaleNumberRecord;
import org.example.entity.NumberStats;
import org.example.exception.NumberFileNotFoundException;
import org.example.exception.NumberProcessingException;
import org.example.io.LocaleNumberFileReader;
import org.example.service.LocaleNumberParser;
import org.example.service.NumberStatsService;

import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);
    private static final String DEFAULT_RESOURCE = "numbers.txt";

    public static void main(String[] args) {
        LocaleNumberFileReader reader = new LocaleNumberFileReader(new LocaleNumberParser());
        NumberStatsService statsService = new NumberStatsService();

        try {
            List<LocaleNumberRecord> records = args.length > 0
                    ? reader.readFromPath(Path.of(args[0]))
                    : reader.readFromClasspath(DEFAULT_RESOURCE);

            NumberStats stats = statsService.calculate(records);

            LOGGER.info("=== Lab 10: locale floating-point numbers ===");
            for (LocaleNumberRecord record : stats.getRecords()) {
                LOGGER.info("{} => {}", record.getLocale().toLanguageTag(),
                        String.format(Locale.ROOT, "%.6f", record.getValue()));
            }
            LOGGER.info("Count: {}", stats.size());
            LOGGER.info("Sum: {}", String.format(Locale.ROOT, "%.6f", stats.getSum()));
            LOGGER.info("Average: {}", String.format(Locale.ROOT, "%.6f", stats.getAverage()));
        } catch (NumberFileNotFoundException ex) {
            LOGGER.error("File error: {}", ex.getMessage());
        } catch (NumberProcessingException ex) {
            LOGGER.error("Processing error: {}", ex.getMessage());
        } catch (OutOfMemoryError error) {
            LOGGER.error("Out of memory", error);
        } catch (Exception ex) {
            LOGGER.error("Unexpected error", ex);
        }
    }
}
