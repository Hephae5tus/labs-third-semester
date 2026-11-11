package org.example.entity;

import org.example.entity.enums.PropulsionType;
import org.example.entity.enums.VehicleStatus;
import org.example.entity.enums.VehicleType;
import org.example.service.VehicleInfoEditable;
import org.example.service.VehicleMaintenance;

import java.util.Objects;

public abstract class Vehicle implements VehicleInfoEditable, VehicleMaintenance {

    private String registrationNumber;
    private String brand;
    private String model;
    private String vin;
    private String owner;
    private PropulsionType propulsionType;
    private VehicleStatus status;
    private double fuelLevel;
    private int mileage;
    private String lastServiceNote;

    protected Vehicle(String registrationNumber,
                      String brand,
                      String model,
                      String vin,
                      String owner,
                      PropulsionType propulsionType) {
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.model = model;
        this.vin = vin;
        this.owner = owner;
        this.propulsionType = propulsionType;
        this.status = VehicleStatus.READY;
        this.fuelLevel = 50.0;
        this.mileage = 0;
        this.lastServiceNote = "";
    }

    public abstract VehicleType getVehicleType();

    @Override
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    @Override
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    @Override
    public String getBrand() {
        return brand;
    }

    @Override
    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public String getModel() {
        return model;
    }

    @Override
    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String getVin() {
        return vin;
    }

    @Override
    public void setVin(String vin) {
        this.vin = vin;
    }

    @Override
    public String getOwner() {
        return owner;
    }

    @Override
    public void setOwner(String owner) {
        this.owner = owner;
    }

    @Override
    public PropulsionType getPropulsionType() {
        return propulsionType;
    }

    @Override
    public void setPropulsionType(PropulsionType propulsionType) {
        this.propulsionType = propulsionType;
    }

    @Override
    public VehicleStatus getStatus() {
        return status;
    }

    @Override
    public void setStatus(VehicleStatus status) {
        this.status = status;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public String getLastServiceNote() {
        return lastServiceNote;
    }

    protected void setLastServiceNote(String lastServiceNote) {
        this.lastServiceNote = lastServiceNote;
    }

    @Override
    public void refuel(double amount) {
        if (propulsionType == PropulsionType.HUMAN) {
            status = VehicleStatus.READY;
            return;
        }
        if (amount <= 0) {
            status = VehicleStatus.NEEDS_REFUEL;
            return;
        }
        fuelLevel = Math.min(100.0, fuelLevel + amount);
        status = VehicleStatus.READY;
        lastServiceNote = "refuel " + amount;
    }

    @Override
    public void repair(String description) {
        status = VehicleStatus.READY;
        lastServiceNote = "repair: " + description;
    }

    @Override
    public void service() {
        mileage++;
        status = VehicleStatus.READY;
        lastServiceNote = "service";
    }

    @Override
    public boolean passInspection() {
        boolean passed = fuelLevel >= 10.0 || propulsionType == PropulsionType.HUMAN;
        status = passed ? VehicleStatus.READY : VehicleStatus.INSPECTION_FAILED;
        lastServiceNote = passed ? "ok" : "failed";
        return passed;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vehicle vehicle)) {
            return false;
        }
        return Objects.equals(vin, vehicle.vin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vin);
    }

    @Override
    public String toString() {
        return getVehicleType() + " " + registrationNumber + " " + brand + " " + model
                + " owner=" + owner + " status=" + status;
    }
}
