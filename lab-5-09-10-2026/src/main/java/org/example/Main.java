package org.example;

import org.example.entity.Europe;
import org.example.factory.EuropeFactory;
import org.example.io.EuropeDataReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        EuropeFactory factory = new EuropeFactory();
        EuropeDataReader reader = new EuropeDataReader(factory);

        Europe europe = reader.readFromClasspath("europe-data.txt");
        log.info("loaded {}", europe);

        List<Europe.State> history = new ArrayList<>(europe.getHistory());
        log.info("states: {}", history.size());

        history.sort(new Comparator<Europe.State>() {
            @Override
            public int compare(Europe.State a, Europe.State b) {
                return Integer.compare(a.getSinceYear(), b.getSinceYear());
            }
        });

        log.info("sorted by year:");
        for (Europe.State state : history) {
            log.info("{}", state);
        }

        List<Europe.State> existing = new ArrayList<>();
        for (Europe.State state : history) {
            if (state.isExisting()) {
                existing.add(state);
            }
        }
        existing.sort(new Comparator<Europe.State>() {
            @Override
            public int compare(Europe.State a, Europe.State b) {
                return Double.compare(b.getAreaKm2(), a.getAreaKm2());
            }
        });

        log.info("existing by area:");
        for (Europe.State state : existing) {
            log.info("{} - {} km2", state.getStateName(), state.getAreaKm2());
        }
    }
}
