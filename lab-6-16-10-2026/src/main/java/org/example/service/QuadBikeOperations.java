package org.example.service;

public interface QuadBikeOperations {

    void engageFourWheelDrive();

    void engageTwoWheelDrive();

    void toggleWinch(boolean enabled);

    boolean isFourWheelDriveActive();

    boolean isWinchEnabled();
}
