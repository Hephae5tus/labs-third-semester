package org.example.manager;

import org.example.comparator.VehicleByBrandComparator;
import org.example.entity.Car;
import org.example.entity.Vehicle;
import org.example.entity.enums.BodyType;
import org.example.entity.enums.PropulsionType;
import org.example.entity.enums.VehicleType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class VehicleFleetManagerTest {

    @Test
    void sortsAndFinds() {
        Car first = new Car("B-2", "Toyota", "Camry", "JTDBR32E720012345", "Ivanov",
                PropulsionType.PETROL, 4, BodyType.SEDAN, 2.5);
        Car second = new Car("A-1", "BMW", "X5", "WBAFR7C50BC123456", "Petrov",
                PropulsionType.DIESEL, 5, BodyType.SUV, 3.0);
        VehicleFleetManager manager = new VehicleFleetManager(List.of(first, second));

        List<Vehicle> sorted = manager.sort(new VehicleByBrandComparator());
        assertEquals("BMW", sorted.get(0).getBrand());
        assertEquals(2, manager.findByType(VehicleType.CAR).size());
        assertEquals(1, manager.findByOwner("ivanov").size());
        assertNotNull(manager.findByVin("WBAFR7C50BC123456"));
        assertEquals(2, manager.size());
    }
}
