package org.example.factory;

import org.example.entity.Territory;

public abstract class TerritoryFactory {

    public abstract Territory createTerritory(String name, double areaKm2, String region);
}
