package org.example.entity;

import org.example.entity.enums.FrameType;
import org.example.entity.enums.PropulsionType;
import org.example.entity.enums.VehicleType;
import org.example.service.BicycleOperations;

public class Bicycle extends Vehicle implements BicycleOperations {

    private int gearCount;
    private FrameType frameType;
    private boolean hasBasket;
    private int currentGear;
    private boolean bellRung;

    public Bicycle(String registrationNumber,
                   String brand,
                   String model,
                   String vin,
                   String owner,
                   PropulsionType propulsionType,
                   int gearCount,
                   FrameType frameType,
                   boolean hasBasket) {
        super(registrationNumber, brand, model, vin, owner, propulsionType);
        this.gearCount = gearCount;
        this.frameType = frameType;
        this.hasBasket = hasBasket;
        this.currentGear = 1;
        this.bellRung = false;
        setFuelLevel(100.0);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.BICYCLE;
    }

    public int getGearCount() {
        return gearCount;
    }

    public void setGearCount(int gearCount) {
        this.gearCount = gearCount;
    }

    public FrameType getFrameType() {
        return frameType;
    }

    public void setFrameType(FrameType frameType) {
        this.frameType = frameType;
    }

    public boolean hasBasket() {
        return hasBasket;
    }

    public void setHasBasket(boolean hasBasket) {
        this.hasBasket = hasBasket;
    }

    @Override
    public void shiftGear(int gear) {
        if (gear < 1) {
            currentGear = 1;
        } else if (gear > gearCount) {
            currentGear = gearCount;
        } else {
            currentGear = gear;
        }
    }

    @Override
    public void ringBell() {
        bellRung = true;
    }

    @Override
    public int getCurrentGear() {
        return currentGear;
    }

    @Override
    public boolean isBellRung() {
        return bellRung;
    }

    @Override
    public String toString() {
        return super.toString()
                + " Bicycle{gearCount=" + gearCount
                + ", frameType=" + frameType
                + ", hasBasket=" + hasBasket
                + '}';
    }
}
