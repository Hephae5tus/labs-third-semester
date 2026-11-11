package org.example.factory;

import org.example.entity.Europe;
import org.example.entity.Territory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EuropeFactory extends TerritoryFactory {

    private static final Logger log = LoggerFactory.getLogger(EuropeFactory.class);

    private static final String DEFAULT_NAME = "Europe";
    private static final double DEFAULT_AREA = 10180000.0;
    private static final String DEFAULT_REGION = "West";

    @Override
    public Territory createTerritory(String name, double areaKm2, String region) {
        return createEurope(name, areaKm2, region);
    }

    public Europe createEurope(String name, double areaKm2, String region) {
        if (name == null || name.isBlank()) {
            name = DEFAULT_NAME;
            log.warn("empty name, used default");
        }
        if (areaKm2 <= 0) {
            areaKm2 = DEFAULT_AREA;
            log.warn("invalid area, used default");
        }
        if (region == null || region.isBlank()) {
            region = DEFAULT_REGION;
            log.warn("empty region, used default");
        }

        Europe europe = new Europe(name.trim(), areaKm2, region.trim());
        log.info("created {}", europe);
        return europe;
    }

    public Europe createDefaultEurope() {
        return createEurope(DEFAULT_NAME, DEFAULT_AREA, DEFAULT_REGION);
    }
}
