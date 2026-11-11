package org.example.manager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.Vehicle;
import org.example.entity.enums.VehicleType;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class VehicleFleetManager {

    private static final Logger LOGGER = LogManager.getLogger(VehicleFleetManager.class);

    private final List<Vehicle> vehicles;

    public VehicleFleetManager(List<Vehicle> vehicles) {
        this.vehicles = new ArrayList<>(vehicles);
    }

    public List<Vehicle> getAll() {
        return new ArrayList<>(vehicles);
    }

    public List<Vehicle> sort(Comparator<Vehicle> comparator) {
        List<Vehicle> sorted = new ArrayList<>(vehicles);
        sorted.sort(comparator);
        LOGGER.debug("Sorted by {}", comparator.getClass().getSimpleName());
        return sorted;
    }

    public List<Vehicle> findByType(VehicleType type) {
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleType() == type) {
                result.add(vehicle);
            }
        }
        return result;
    }

    public List<Vehicle> findByOwner(String owner) {
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getOwner().equalsIgnoreCase(owner)) {
                result.add(vehicle);
            }
        }
        return result;
    }

    public Vehicle findByVin(String vin) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVin().equalsIgnoreCase(vin)) {
                return vehicle;
            }
        }
        return null;
    }

    public int size() {
        return vehicles.size();
    }
}
