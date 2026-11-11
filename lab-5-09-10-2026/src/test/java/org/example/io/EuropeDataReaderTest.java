package org.example.io;

import org.example.entity.Europe;
import org.example.factory.EuropeFactory;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EuropeDataReaderTest {

    private final EuropeDataReader reader = new EuropeDataReader(new EuropeFactory());

    @Test
    void readFile() {
        Europe europe = reader.readFromClasspath("europe-data.txt");

        assertEquals("Europe", europe.getName());
        assertEquals(7, europe.getHistory().size());
        assertTrue(europe.getHistory().stream()
                .anyMatch(s -> "France".equals(s.getStateName())));
        assertTrue(europe.getHistory().stream()
                .anyMatch(s -> "Monaco".equals(s.getStateName())));
    }

    @Test
    void sortByYear() {
        Europe europe = reader.readFromClasspath("europe-data.txt");
        List<Europe.State> history = new ArrayList<>(europe.getHistory());

        history.sort(new Comparator<Europe.State>() {
            @Override
            public int compare(Europe.State a, Europe.State b) {
                return Integer.compare(a.getSinceYear(), b.getSinceYear());
            }
        });

        assertEquals(1918, history.get(0).getSinceYear());
    }
}
