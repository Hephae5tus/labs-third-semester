package org.example.repository;

import org.example.model.ScoreRecord;

import java.util.ArrayList;
import java.util.List;

public class MockScoreRepository implements ScoreRepository {

    private List<ScoreRecord> records = new ArrayList<>();
    private int saveCalls;

    @Override
    public List<ScoreRecord> load() {
        return new ArrayList<>(records);
    }

    @Override
    public void save(List<ScoreRecord> records) {
        this.records = new ArrayList<>(records);
        saveCalls++;
    }

    public int getSaveCalls() {
        return saveCalls;
    }
}
