package org.example.service;

public interface BicycleOperations {

    void shiftGear(int gear);

    void ringBell();

    int getCurrentGear();

    boolean isBellRung();
}
