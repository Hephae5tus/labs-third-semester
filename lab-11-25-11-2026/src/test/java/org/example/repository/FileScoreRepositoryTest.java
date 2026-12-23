package org.example.repository;

import org.example.model.ScoreRecord;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileScoreRepositoryTest {

    @TempDir
    Path dir;

    @Test
    void saveAndLoad() {
        FileScoreRepository repository = new FileScoreRepository(dir.resolve("scores.txt"));
        repository.save(List.of(new ScoreRecord("Alex", 40), new ScoreRecord("Ira", 15)));

        List<ScoreRecord> loaded = repository.load();
        assertEquals(2, loaded.size());
        assertEquals("Alex", loaded.get(0).getPlayerName());
        assertEquals(40, loaded.get(0).getScore());
    }

    @Test
    void missingFileReturnsEmpty() {
        FileScoreRepository repository = new FileScoreRepository(dir.resolve("missing.txt"));
        assertTrue(repository.load().isEmpty());
    }

    @Test
    void skipsBrokenLines() throws Exception {
        Path file = dir.resolve("broken.txt");
        Files.writeString(file, "ok;10\nbad-line\nalso;xx\n");
        FileScoreRepository repository = new FileScoreRepository(file);
        List<ScoreRecord> loaded = repository.load();
        assertEquals(1, loaded.size());
        assertEquals(10, loaded.get(0).getScore());
    }
}
