package org.example.service;

public interface ScooterOperations {

    void fold();

    void unfold();

    void setMaxSpeedLimit(int maxSpeed);

    boolean isFolded();

    int getMaxSpeedLimit();
}
