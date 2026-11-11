package org.example.entity;

public class Territory {

    private final String name;
    private final double areaKm2;

    public Territory(String name, double areaKm2) {
        this.name = name;
        this.areaKm2 = areaKm2;
    }

    public String getName() {
        return name;
    }

    public double getAreaKm2() {
        return areaKm2;
    }

    @Override
    public String toString() {
        return "Territory{name='" + name + "', areaKm2=" + areaKm2 + '}';
    }
}
