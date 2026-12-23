package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.exception.InvalidPlayerNameException;
import org.example.model.ScoreRecord;
import org.example.repository.ScoreRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ScoreService {

    private static final Logger LOGGER = LogManager.getLogger(ScoreService.class);
    private static final int MAX_RECORDS = 10;

    private final ScoreRepository repository;

    public ScoreService(ScoreRepository repository) {
        this.repository = repository;
    }

    public void validatePlayerName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidPlayerNameException("Введите имя игрока");
        }
        if (name.trim().length() > 20) {
            throw new InvalidPlayerNameException("Имя не длиннее 20 символов");
        }
        if (name.contains(";")) {
            throw new InvalidPlayerNameException("Имя не должно содержать символ ;");
        }
    }

    public List<ScoreRecord> getTopScores() {
        List<ScoreRecord> records = new ArrayList<>(repository.load());
        records.sort(Comparator.comparingInt(ScoreRecord::getScore).reversed());
        return records;
    }

    public void addScore(String playerName, int score) {
        validatePlayerName(playerName);
        if (score < 0) {
            throw new IllegalArgumentException("Счёт не может быть отрицательным");
        }
        List<ScoreRecord> records = new ArrayList<>(repository.load());
        records.add(new ScoreRecord(playerName.trim(), score));
        records.sort(Comparator.comparingInt(ScoreRecord::getScore).reversed());
        if (records.size() > MAX_RECORDS) {
            records = new ArrayList<>(records.subList(0, MAX_RECORDS));
        }
        repository.save(records);
        LOGGER.info("Score saved: {} {}", playerName.trim(), score);
    }

    public int bestScore() {
        return getTopScores().stream().mapToInt(ScoreRecord::getScore).max().orElse(0);
    }
}
