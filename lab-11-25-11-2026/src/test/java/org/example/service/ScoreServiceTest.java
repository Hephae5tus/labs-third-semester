package org.example.service;

import org.example.exception.InvalidPlayerNameException;
import org.example.model.ScoreRecord;
import org.example.repository.MockScoreRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ScoreServiceTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "name;bad", "this-name-is-way-too-long"})
    void rejectsInvalidNames(String name) {
        ScoreService service = new ScoreService(new MockScoreRepository());
        assertThrows(InvalidPlayerNameException.class, () -> service.validatePlayerName(name));
    }

    @Test
    void acceptsNormalName() {
        ScoreService service = new ScoreService(new MockScoreRepository());
        service.validatePlayerName("Alex");
    }

    @Test
    void addScoreSavesThroughRepository() {
        MockScoreRepository repository = new MockScoreRepository();
        repository.save(List.of(new ScoreRecord("Ann", 5)));
        ScoreService service = new ScoreService(repository);

        service.addScore("Bob", 12);

        List<ScoreRecord> saved = repository.load();
        assertEquals(2, repository.getSaveCalls());
        assertEquals("Bob", saved.get(0).getPlayerName());
        assertEquals(12, saved.get(0).getScore());
    }

    @Test
    void rejectsNegativeScore() {
        ScoreService service = new ScoreService(new MockScoreRepository());
        assertThrows(IllegalArgumentException.class, () -> service.addScore("Alex", -1));
    }

    @Test
    void bestScoreFromRepository() {
        MockScoreRepository repository = new MockScoreRepository();
        repository.save(List.of(
                new ScoreRecord("A", 3),
                new ScoreRecord("B", 9)
        ));
        ScoreService service = new ScoreService(repository);
        assertEquals(9, service.bestScore());
    }
}
