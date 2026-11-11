package org.example.entity;

import org.example.entity.enums.PropulsionType;
import org.example.entity.enums.VehicleType;
import org.example.service.MotorcycleOperations;

public class Motorcycle extends Vehicle implements MotorcycleOperations {

    private double engineVolume;
    private boolean hasSidecar;
    private int seatCount;
    private boolean kickstandEngaged;
    private boolean sidecarAttached;

    public Motorcycle(String registrationNumber,
                      String brand,
                      String model,
                      String vin,
                      String owner,
                      PropulsionType propulsionType,
                      double engineVolume,
                      boolean hasSidecar,
                      int seatCount) {
        super(registrationNumber, brand, model, vin, owner, propulsionType);
        this.engineVolume = engineVolume;
        this.hasSidecar = hasSidecar;
        this.seatCount = seatCount;
        this.kickstandEngaged = true;
        this.sidecarAttached = hasSidecar;
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.MOTORCYCLE;
    }

    public double getEngineVolume() {
        return engineVolume;
    }

    public void setEngineVolume(double engineVolume) {
        this.engineVolume = engineVolume;
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }

    public int getSeatCount() {
        return seatCount;
    }

    public void setSeatCount(int seatCount) {
        this.seatCount = seatCount;
    }

    @Override
    public void engageKickstand() {
        kickstandEngaged = true;
    }

    @Override
    public void retractKickstand() {
        kickstandEngaged = false;
    }

    @Override
    public void attachSidecar() {
        hasSidecar = true;
        sidecarAttached = true;
    }

    @Override
    public void detachSidecar() {
        sidecarAttached = false;
        hasSidecar = false;
    }

    @Override
    public boolean isKickstandEngaged() {
        return kickstandEngaged;
    }

    @Override
    public boolean hasSidecarAttached() {
        return sidecarAttached;
    }

    @Override
    public String toString() {
        return super.toString()
                + " Motorcycle{engineVolume=" + engineVolume
                + ", hasSidecar=" + hasSidecar
                + ", seatCount=" + seatCount
                + '}';
    }
}
