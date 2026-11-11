package org.example.entity;

import org.example.entity.enums.BodyType;
import org.example.entity.enums.PropulsionType;
import org.example.entity.enums.VehicleType;
import org.example.service.CarOperations;

public class Car extends Vehicle implements CarOperations {

    private int doors;
    private BodyType bodyType;
    private double engineVolume;
    private boolean trunkOpen;
    private int climateTemperature;

    public Car(String registrationNumber,
               String brand,
               String model,
               String vin,
               String owner,
               PropulsionType propulsionType,
               int doors,
               BodyType bodyType,
               double engineVolume) {
        super(registrationNumber, brand, model, vin, owner, propulsionType);
        this.doors = doors;
        this.bodyType = bodyType;
        this.engineVolume = engineVolume;
        this.trunkOpen = false;
        this.climateTemperature = 22;
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.CAR;
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    public BodyType getBodyType() {
        return bodyType;
    }

    public void setBodyType(BodyType bodyType) {
        this.bodyType = bodyType;
    }

    public double getEngineVolume() {
        return engineVolume;
    }

    public void setEngineVolume(double engineVolume) {
        this.engineVolume = engineVolume;
    }

    @Override
    public void openTrunk() {
        trunkOpen = true;
    }

    @Override
    public void closeTrunk() {
        trunkOpen = false;
    }

    @Override
    public void setClimateTemperature(int celsius) {
        climateTemperature = celsius;
    }

    @Override
    public boolean isTrunkOpen() {
        return trunkOpen;
    }

    @Override
    public int getClimateTemperature() {
        return climateTemperature;
    }

    @Override
    public String toString() {
        return super.toString()
                + " Car{doors=" + doors
                + ", bodyType=" + bodyType
                + ", engineVolume=" + engineVolume
                + '}';
    }
}
