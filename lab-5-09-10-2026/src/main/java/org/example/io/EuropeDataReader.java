package org.example.io;

import org.example.entity.Europe;
import org.example.factory.EuropeFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class EuropeDataReader {

    private static final Logger log = LoggerFactory.getLogger(EuropeDataReader.class);

    private final EuropeFactory factory;

    public EuropeDataReader(EuropeFactory factory) {
        this.factory = factory;
    }

    public Europe readFromClasspath(String resourceName) {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (in == null) {
                log.error("file not found: {}", resourceName);
                return factory.createDefaultEurope();
            }
            return read(new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)));
        } catch (IOException e) {
            log.error("read error: {}", e.getMessage());
            return factory.createDefaultEurope();
        }
    }

    private Europe read(BufferedReader reader) throws IOException {
        Europe europe = null;
        String line;
        int lineNumber = 0;

        while ((line = reader.readLine()) != null) {
            lineNumber++;
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }

            String[] parts = line.split(";");
            String type = parts[0].trim().toUpperCase();

            if (type.equals("EUROPE")) {
                Europe parsed = parseEurope(parts, lineNumber);
                if (parsed != null) {
                    europe = parsed;
                }
            } else if (type.equals("STATE")) {
                if (europe == null) {
                    log.warn("line {}: STATE before EUROPE, default Europe", lineNumber);
                    europe = factory.createDefaultEurope();
                }
                parseState(europe, parts, lineNumber);
            } else {
                log.warn("line {}: unknown type {}", lineNumber, parts[0]);
            }
        }

        if (europe == null) {
            log.warn("no EUROPE in file, defaults");
            europe = factory.createDefaultEurope();
        }
        return europe;
    }

    private Europe parseEurope(String[] parts, int lineNumber) {
        if (parts.length < 4) {
            log.warn("line {}: bad EUROPE, skip", lineNumber);
            return null;
        }
        try {
            String name = parts[1].trim();
            double area = Double.parseDouble(parts[2].trim());
            String region = parts[3].trim();
            return factory.createEurope(name, area, region);
        } catch (NumberFormatException e) {
            log.warn("line {}: bad EUROPE area, skip", lineNumber);
            return null;
        }
    }

    private void parseState(Europe europe, String[] parts, int lineNumber) {
        if (parts.length < 6) {
            log.warn("line {}: bad STATE, skip", lineNumber);
            return;
        }
        try {
            String stateName = parts[1].trim();
            int sinceYear = Integer.parseInt(parts[2].trim());
            String untilRaw = parts[3].trim();
            Integer untilYear = null;
            if (!untilRaw.equalsIgnoreCase("NONE") && !untilRaw.isEmpty()) {
                untilYear = Integer.parseInt(untilRaw);
            }
            String capital = parts[4].trim();
            double area = Double.parseDouble(parts[5].trim());

            if (stateName.isEmpty() || capital.isEmpty() || area <= 0 || sinceYear <= 0) {
                log.warn("line {}: invalid STATE, skip", lineNumber);
                return;
            }
            if (untilYear != null && untilYear < sinceYear) {
                log.warn("line {}: until < since, skip", lineNumber);
                return;
            }

            Europe.State state = europe.createState(stateName, sinceYear, untilYear, capital, area);
            log.debug("line {}: {}", lineNumber, state);
        } catch (NumberFormatException e) {
            log.warn("line {}: bad numbers in STATE, skip", lineNumber);
        }
    }
}
