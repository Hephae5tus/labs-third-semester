package org.example.factory;

import org.example.entity.Car;
import org.example.entity.enums.VehicleType;
import org.example.exception.InvalidVehicleDataException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConcreteVehicleCreatorTest {

    @Test
    void createUsesFactoryMethod() throws Exception {
        ConcreteVehicleCreator creator = new ConcreteVehicleCreator();
        VehicleData data = new VehicleData(
                VehicleType.CAR, "1", "Toyota", "Camry", "JTDBR32E720012345",
                "Owner", "PETROL", "4", "SEDAN", "2.5");
        assertInstanceOf(Car.class, creator.create(data));
    }

    @Test
    void createRejectsNullData() {
        ConcreteVehicleCreator creator = new ConcreteVehicleCreator();
        assertThrows(InvalidVehicleDataException.class, () -> creator.create(null));
    }
}
