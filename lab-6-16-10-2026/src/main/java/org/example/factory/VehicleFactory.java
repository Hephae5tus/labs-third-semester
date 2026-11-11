package org.example.factory;

import org.example.entity.Vehicle;
import org.example.exception.InvalidVehicleDataException;

public interface VehicleFactory {

    Vehicle createVehicle(VehicleData data) throws InvalidVehicleDataException;
}
