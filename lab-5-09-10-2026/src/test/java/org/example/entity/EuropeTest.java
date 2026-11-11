package org.example.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EuropeTest {

    @Test
    void createState() {
        Europe europe = new Europe("Europe", 10000000, "West");
        Europe.State france = europe.createState("France", 1958, null, "Paris", 643801);

        assertEquals(1, europe.getHistory().size());
        assertTrue(france.isExisting());
        assertEquals("France", france.getStateName());
    }

    @Test
    void dissolvedState() {
        Europe europe = new Europe("Europe", 10000000, "West");
        Europe.State ussr = europe.createState("USSR", 1922, 1991, "Moscow", 22402200);

        assertFalse(ussr.isExisting());
        assertEquals(1991, ussr.getUntilYear());
    }

    @Test
    void inheritance() {
        Europe europe = new Europe("Europe", 10180000, "West");

        assertEquals("Europe", europe.getName());
        assertEquals(10180000, europe.getAreaKm2());
        assertEquals("West", europe.getRegion());
    }
}
