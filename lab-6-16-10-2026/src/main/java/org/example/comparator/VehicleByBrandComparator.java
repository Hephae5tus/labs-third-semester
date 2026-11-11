package org.example.comparator;

import org.example.entity.Vehicle;

import java.util.Comparator;

public class VehicleByBrandComparator implements Comparator<Vehicle> {

    @Override
    public int compare(Vehicle first, Vehicle second) {
        return first.getBrand().compareToIgnoreCase(second.getBrand());
    }
}
