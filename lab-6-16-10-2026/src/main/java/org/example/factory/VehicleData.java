package org.example.factory;

import org.example.entity.enums.VehicleType;

public class VehicleData {

    private final VehicleType type;
    private final String registrationNumber;
    private final String brand;
    private final String model;
    private final String vin;
    private final String owner;
    private final String propulsion;
    private final String[] extras;

    public VehicleData(VehicleType type,
                       String registrationNumber,
                       String brand,
                       String model,
                       String vin,
                       String owner,
                       String propulsion,
                       String... extras) {
        this.type = type;
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.model = model;
        this.vin = vin;
        this.owner = owner;
        this.propulsion = propulsion;
        this.extras = extras == null ? new String[0] : extras;
    }

    public VehicleType getType() {
        return type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getVin() {
        return vin;
    }

    public String getOwner() {
        return owner;
    }

    public String getPropulsion() {
        return propulsion;
    }

    public String[] getExtras() {
        return extras;
    }

    public String getExtra(int index) {
        return extras[index];
    }
}
