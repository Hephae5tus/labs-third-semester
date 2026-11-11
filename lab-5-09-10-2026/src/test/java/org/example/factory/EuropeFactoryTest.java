package org.example.factory;

import org.example.entity.Europe;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class EuropeFactoryTest {

    private final EuropeFactory factory = new EuropeFactory();

    @Test
    void createValid() {
        Europe europe = factory.createEurope("Europe", 10180000, "West");

        assertEquals("Europe", europe.getName());
        assertEquals(10180000, europe.getAreaKm2());
        assertEquals("West", europe.getRegion());
    }

    @Test
    void createInvalidUsesDefaults() {
        Europe europe = factory.createEurope("  ", -1, " ");

        assertEquals("Europe", europe.getName());
        assertEquals(10180000.0, europe.getAreaKm2());
        assertEquals("West", europe.getRegion());
    }

    @Test
    void factoryMethod() {
        assertInstanceOf(Europe.class, factory.createTerritory("Europe", 1, "R"));
    }
}
