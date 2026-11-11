package org.example.factory;

import org.example.entity.Bicycle;
import org.example.entity.Car;
import org.example.entity.Motorcycle;
import org.example.entity.QuadBike;
import org.example.entity.Scooter;
import org.example.entity.enums.BodyType;
import org.example.entity.enums.DriveType;
import org.example.entity.enums.VehicleType;
import org.example.exception.InvalidVehicleDataException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DefaultVehicleFactoryTest {

    private final DefaultVehicleFactory factory = new DefaultVehicleFactory();

    @Test
    void createsAllTypes() throws Exception {
        Car car = (Car) factory.createVehicle(new VehicleData(
                VehicleType.CAR, "1", "Toyota", "Camry", "JTDBR32E720012345",
                "Owner", "PETROL", "4", "SEDAN", "2.5"));
        assertEquals(BodyType.SEDAN, car.getBodyType());

        Bicycle bicycle = (Bicycle) factory.createVehicle(new VehicleData(
                VehicleType.BICYCLE, "B1", "Trek", "FX", "TRKFX30001234567",
                "Owner", "HUMAN", "21", "HYBRID", "true"));
        assertEquals(21, bicycle.getGearCount());

        Scooter scooter = (Scooter) factory.createVehicle(new VehicleData(
                VehicleType.SCOOTER, "S1", "Xiaomi", "Pro", "XMIMPR200055555",
                "Owner", "ELECTRIC", "true", "25", "true"));
        assertTrue(scooter.isElectric());

        Motorcycle motorcycle = (Motorcycle) factory.createVehicle(new VehicleData(
                VehicleType.MOTORCYCLE, "M1", "Yamaha", "MT", "YAMMT0700123456",
                "Owner", "PETROL", "689", "false", "2"));
        assertEquals(689, motorcycle.getEngineVolume());

        QuadBike quadBike = (QuadBike) factory.createVehicle(new VehicleData(
                VehicleType.QUADBIKE, "Q1", "Can-Am", "Out", "CANOUT001234567",
                "Owner", "PETROL", "4WD", "150", "true"));
        assertEquals(DriveType.FOUR_WD, quadBike.getDriveType());
    }

    @Test
    void rejectsInvalidData() {
        assertThrows(InvalidVehicleDataException.class, () -> factory.createVehicle(new VehicleData(
                VehicleType.CAR, "1", "Toyota", "Camry", "SHORT",
                "Owner", "PETROL", "4", "SEDAN", "2.5")));

        assertThrows(InvalidVehicleDataException.class, () -> factory.createVehicle(new VehicleData(
                VehicleType.CAR, "1", " ", "Camry", "JTDBR32E720012345",
                "Owner", "PETROL", "4", "SEDAN", "2.5")));

        assertThrows(InvalidVehicleDataException.class, () -> factory.createVehicle(new VehicleData(
                VehicleType.SCOOTER, "S1", "Xiaomi", "Pro", "XMIMPR200055555",
                "Owner", "WATER", "true", "25", "true")));
    }
}
