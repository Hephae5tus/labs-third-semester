package org.example.comparator;

import org.example.entity.Car;
import org.example.entity.Vehicle;
import org.example.entity.enums.BodyType;
import org.example.entity.enums.PropulsionType;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VehicleComparatorTest {

    @Test
    void sortsByBrand() {
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(car("1", "Toyota", "Camry", "VIN0000000001"));
        vehicles.add(car("2", "BMW", "X5", "VIN0000000002"));
        vehicles.sort(new VehicleByBrandComparator());
        assertEquals("BMW", vehicles.get(0).getBrand());
    }

    @Test
    void sortsByOwner() {
        Car first = car("1", "A", "A", "VIN0000000001");
        first.setOwner("Zed");
        Car second = car("2", "B", "B", "VIN0000000002");
        second.setOwner("Ann");

        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(first);
        vehicles.add(second);
        vehicles.sort(new VehicleByOwnerComparator());
        assertEquals("Ann", vehicles.get(0).getOwner());
    }

    @Test
    void sortsByRegistration() {
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(car("B-2", "A", "A", "VIN0000000001"));
        vehicles.add(car("A-1", "B", "B", "VIN0000000002"));
        vehicles.sort(new VehicleByRegistrationComparator());
        assertEquals("A-1", vehicles.get(0).getRegistrationNumber());
    }

    private Car car(String reg, String brand, String model, String vin) {
        return new Car(reg, brand, model, vin, "Owner",
                PropulsionType.PETROL, 4, BodyType.SEDAN, 2.0);
    }
}
