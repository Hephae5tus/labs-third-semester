package org.example.factory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.Vehicle;
import org.example.exception.InvalidVehicleDataException;

public abstract class VehicleCreator {

    private static final Logger LOGGER = LogManager.getLogger(VehicleCreator.class);

    protected abstract Vehicle factoryMethod(VehicleData data) throws InvalidVehicleDataException;

    public Vehicle create(VehicleData data) throws InvalidVehicleDataException {
        if (data == null) {
            throw new InvalidVehicleDataException("Vehicle data is null");
        }
        Vehicle vehicle = factoryMethod(data);
        LOGGER.info("Created: {}", vehicle);
        return vehicle;
    }
}
