package org.example.entity;

import org.example.entity.enums.PropulsionType;
import org.example.entity.enums.VehicleType;
import org.example.service.ScooterOperations;

public class Scooter extends Vehicle implements ScooterOperations {

    private boolean electric;
    private int maxSpeed;
    private boolean foldable;
    private boolean folded;
    private int maxSpeedLimit;

    public Scooter(String registrationNumber,
                   String brand,
                   String model,
                   String vin,
                   String owner,
                   PropulsionType propulsionType,
                   boolean electric,
                   int maxSpeed,
                   boolean foldable) {
        super(registrationNumber, brand, model, vin, owner, propulsionType);
        this.electric = electric;
        this.maxSpeed = maxSpeed;
        this.foldable = foldable;
        this.folded = false;
        this.maxSpeedLimit = maxSpeed;
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.SCOOTER;
    }

    public boolean isElectric() {
        return electric;
    }

    public void setElectric(boolean electric) {
        this.electric = electric;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public boolean isFoldable() {
        return foldable;
    }

    public void setFoldable(boolean foldable) {
        this.foldable = foldable;
    }

    @Override
    public void fold() {
        if (foldable) {
            folded = true;
        }
    }

    @Override
    public void unfold() {
        folded = false;
    }

    @Override
    public void setMaxSpeedLimit(int maxSpeedLimit) {
        this.maxSpeedLimit = Math.min(maxSpeed, Math.max(5, maxSpeedLimit));
    }

    @Override
    public boolean isFolded() {
        return folded;
    }

    @Override
    public int getMaxSpeedLimit() {
        return maxSpeedLimit;
    }

    @Override
    public String toString() {
        return super.toString()
                + " Scooter{electric=" + electric
                + ", maxSpeed=" + maxSpeed
                + ", foldable=" + foldable
                + '}';
    }
}
