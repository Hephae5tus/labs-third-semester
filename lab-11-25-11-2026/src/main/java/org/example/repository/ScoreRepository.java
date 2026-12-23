package org.example.repository;

import org.example.model.ScoreRecord;

import java.util.List;

public interface ScoreRepository {

    List<ScoreRecord> load();

    void save(List<ScoreRecord> records);
}
