package org.example.service;

public interface VehicleMaintenance {

    void refuel(double amount);

    void repair(String description);

    void service();

    boolean passInspection();
}
