package org.example.service;

public interface CarOperations {

    void openTrunk();

    void closeTrunk();

    void setClimateTemperature(int celsius);

    boolean isTrunkOpen();

    int getClimateTemperature();
}
