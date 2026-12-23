package org.example.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.ScoreRecord;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileScoreRepository implements ScoreRepository {

    private static final Logger LOGGER = LogManager.getLogger(FileScoreRepository.class);

    private final Path file;

    public FileScoreRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<ScoreRecord> load() {
        List<ScoreRecord> records = new ArrayList<>();
        if (!Files.exists(file)) {
            LOGGER.warn("Score file not found: {}", file);
            return records;
        }
        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                String[] parts = trimmed.split(";", 2);
                if (parts.length != 2) {
                    LOGGER.warn("Skip invalid score line: {}", line);
                    continue;
                }
                try {
                    records.add(new ScoreRecord(parts[0], Integer.parseInt(parts[1])));
                } catch (NumberFormatException ex) {
                    LOGGER.warn("Skip invalid score value: {}", line);
                }
            }
            LOGGER.info("Loaded {} score records", records.size());
        } catch (IOException ex) {
            LOGGER.error("Cannot read scores from {}", file, ex);
        }
        return records;
    }

    @Override
    public void save(List<ScoreRecord> records) {
        try {
            Path parent = file.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            List<String> lines = new ArrayList<>();
            for (ScoreRecord record : records) {
                lines.add(record.getPlayerName() + ";" + record.getScore());
            }
            Files.write(file, lines, StandardCharsets.UTF_8);
            LOGGER.info("Saved {} score records", records.size());
        } catch (IOException ex) {
            LOGGER.error("Cannot save scores to {}", file, ex);
            throw new IllegalStateException("Не удалось сохранить рекорды");
        }
    }
}
