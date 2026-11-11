package org.example.factory;

import org.example.entity.Vehicle;
import org.example.exception.InvalidVehicleDataException;

public class ConcreteVehicleCreator extends VehicleCreator {

    private final VehicleFactory factory;

    public ConcreteVehicleCreator() {
        this(new DefaultVehicleFactory());
    }

    public ConcreteVehicleCreator(VehicleFactory factory) {
        this.factory = factory;
    }

    @Override
    protected Vehicle factoryMethod(VehicleData data) throws InvalidVehicleDataException {
        return factory.createVehicle(data);
    }
}
