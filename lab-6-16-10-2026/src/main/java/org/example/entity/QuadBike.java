package org.example.entity;

import org.example.entity.enums.DriveType;
import org.example.entity.enums.PropulsionType;
import org.example.entity.enums.VehicleType;
import org.example.service.QuadBikeOperations;

public class QuadBike extends Vehicle implements QuadBikeOperations {

    private DriveType driveType;
    private int cargoCapacityKg;
    private boolean hasWinch;
    private boolean fourWheelDriveActive;
    private boolean winchEnabled;

    public QuadBike(String registrationNumber,
                    String brand,
                    String model,
                    String vin,
                    String owner,
                    PropulsionType propulsionType,
                    DriveType driveType,
                    int cargoCapacityKg,
                    boolean hasWinch) {
        super(registrationNumber, brand, model, vin, owner, propulsionType);
        this.driveType = driveType;
        this.cargoCapacityKg = cargoCapacityKg;
        this.hasWinch = hasWinch;
        this.fourWheelDriveActive = driveType == DriveType.FOUR_WD;
        this.winchEnabled = false;
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.QUADBIKE;
    }

    public DriveType getDriveType() {
        return driveType;
    }

    public void setDriveType(DriveType driveType) {
        this.driveType = driveType;
    }

    public int getCargoCapacityKg() {
        return cargoCapacityKg;
    }

    public void setCargoCapacityKg(int cargoCapacityKg) {
        this.cargoCapacityKg = cargoCapacityKg;
    }

    public boolean hasWinch() {
        return hasWinch;
    }

    public void setHasWinch(boolean hasWinch) {
        this.hasWinch = hasWinch;
    }

    @Override
    public void engageFourWheelDrive() {
        if (driveType == DriveType.FOUR_WD) {
            fourWheelDriveActive = true;
        }
    }

    @Override
    public void engageTwoWheelDrive() {
        fourWheelDriveActive = false;
    }

    @Override
    public void toggleWinch(boolean enabled) {
        if (hasWinch) {
            winchEnabled = enabled;
        }
    }

    @Override
    public boolean isFourWheelDriveActive() {
        return fourWheelDriveActive;
    }

    @Override
    public boolean isWinchEnabled() {
        return winchEnabled;
    }

    @Override
    public String toString() {
        return super.toString()
                + " QuadBike{driveType=" + driveType
                + ", cargoCapacityKg=" + cargoCapacityKg
                + ", hasWinch=" + hasWinch
                + '}';
    }
}
