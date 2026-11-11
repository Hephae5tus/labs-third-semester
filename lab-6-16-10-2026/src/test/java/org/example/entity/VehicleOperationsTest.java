package org.example.entity;

import org.example.entity.enums.BodyType;
import org.example.entity.enums.DriveType;
import org.example.entity.enums.FrameType;
import org.example.entity.enums.PropulsionType;
import org.example.entity.enums.VehicleStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VehicleOperationsTest {

    @Test
    void carOperations() {
        Car car = new Car("1", "Toyota", "Camry", "JTDBR32E720012345", "Owner",
                PropulsionType.PETROL, 4, BodyType.SEDAN, 2.5);
        car.setFuelLevel(5);
        assertFalse(car.passInspection());
        car.refuel(40);
        assertTrue(car.passInspection());
        car.openTrunk();
        car.setClimateTemperature(19);
        car.service();
        assertTrue(car.isTrunkOpen());
        assertEquals(19, car.getClimateTemperature());
        assertEquals(VehicleStatus.READY, car.getStatus());
    }

    @Test
    void otherTypesOperations() {
        Bicycle bicycle = new Bicycle("B", "Trek", "FX", "TRKFX30001234567", "Owner",
                PropulsionType.HUMAN, 21, FrameType.HYBRID, true);
        bicycle.shiftGear(5);
        bicycle.ringBell();
        assertEquals(5, bicycle.getCurrentGear());
        assertTrue(bicycle.isBellRung());

        Scooter scooter = new Scooter("S", "Xiaomi", "Pro", "XMIMPR200055555", "Owner",
                PropulsionType.ELECTRIC, true, 25, true);
        scooter.fold();
        assertTrue(scooter.isFolded());

        Motorcycle motorcycle = new Motorcycle("M", "Yamaha", "MT", "YAMMT0700123456", "Owner",
                PropulsionType.PETROL, 689, false, 2);
        motorcycle.attachSidecar();
        assertTrue(motorcycle.hasSidecarAttached());

        QuadBike quadBike = new QuadBike("Q", "Can-Am", "Out", "CANOUT001234567", "Owner",
                PropulsionType.PETROL, DriveType.FOUR_WD, 150, true);
        quadBike.toggleWinch(true);
        assertTrue(quadBike.isWinchEnabled());
    }
}
