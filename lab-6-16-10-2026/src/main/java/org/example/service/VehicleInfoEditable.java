package org.example.service;

import org.example.entity.enums.PropulsionType;
import org.example.entity.enums.VehicleStatus;

public interface VehicleInfoEditable {

    String getRegistrationNumber();

    void setRegistrationNumber(String registrationNumber);

    String getBrand();

    void setBrand(String brand);

    String getModel();

    void setModel(String model);

    String getVin();

    void setVin(String vin);

    String getOwner();

    void setOwner(String owner);

    PropulsionType getPropulsionType();

    void setPropulsionType(PropulsionType propulsionType);

    VehicleStatus getStatus();

    void setStatus(VehicleStatus status);
}
