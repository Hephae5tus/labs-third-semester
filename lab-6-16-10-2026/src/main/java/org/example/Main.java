package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.comparator.VehicleByBrandComparator;
import org.example.comparator.VehicleByOwnerComparator;
import org.example.comparator.VehicleByRegistrationComparator;
import org.example.entity.Bicycle;
import org.example.entity.Car;
import org.example.entity.Motorcycle;
import org.example.entity.QuadBike;
import org.example.entity.Scooter;
import org.example.entity.Vehicle;
import org.example.entity.enums.VehicleType;
import org.example.manager.VehicleFleetManager;
import org.example.reader.VehicleFileReader;

import java.util.List;

public class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        try {
            VehicleFileReader reader = new VehicleFileReader();
            List<Vehicle> vehicles = reader.readFromClasspath("vehicles.txt");
            VehicleFleetManager manager = new VehicleFleetManager(vehicles);

            LOGGER.info("Loaded vehicles: {}", manager.size());
            for (Vehicle vehicle : manager.getAll()) {
                LOGGER.info(vehicle.toString());
            }

            LOGGER.info("Sort by brand");
            for (Vehicle vehicle : manager.sort(new VehicleByBrandComparator())) {
                LOGGER.info(vehicle.toString());
            }

            LOGGER.info("Sort by owner");
            for (Vehicle vehicle : manager.sort(new VehicleByOwnerComparator())) {
                LOGGER.info(vehicle.toString());
            }

            LOGGER.info("Sort by registration");
            for (Vehicle vehicle : manager.sort(new VehicleByRegistrationComparator())) {
                LOGGER.info(vehicle.toString());
            }

            demonstrateOperations(manager);
        } catch (Exception ex) {
            LOGGER.error("Error", ex);
        }
    }

    private static void demonstrateOperations(VehicleFleetManager manager) {
        for (Vehicle vehicle : manager.findByType(VehicleType.CAR)) {
            Car car = (Car) vehicle;
            car.refuel(20);
            car.openTrunk();
            car.setClimateTemperature(21);
            car.service();
            LOGGER.info("Car: trunk={}, temp={}, inspection={}",
                    car.isTrunkOpen(), car.getClimateTemperature(), car.passInspection());
        }

        for (Vehicle vehicle : manager.findByType(VehicleType.BICYCLE)) {
            Bicycle bicycle = (Bicycle) vehicle;
            bicycle.shiftGear(5);
            bicycle.ringBell();
            bicycle.service();
            LOGGER.info("Bicycle: gear={}, bell={}",
                    bicycle.getCurrentGear(), bicycle.isBellRung());
        }

        for (Vehicle vehicle : manager.findByType(VehicleType.SCOOTER)) {
            Scooter scooter = (Scooter) vehicle;
            scooter.refuel(30);
            scooter.fold();
            scooter.setMaxSpeedLimit(20);
            LOGGER.info("Scooter: folded={}, maxSpeed={}",
                    scooter.isFolded(), scooter.getMaxSpeedLimit());
        }

        for (Vehicle vehicle : manager.findByType(VehicleType.MOTORCYCLE)) {
            Motorcycle motorcycle = (Motorcycle) vehicle;
            motorcycle.retractKickstand();
            motorcycle.repair("oil change");
            LOGGER.info("Motorcycle: kickstand={}, sidecar={}",
                    motorcycle.isKickstandEngaged(), motorcycle.hasSidecarAttached());
        }

        for (Vehicle vehicle : manager.findByType(VehicleType.QUADBIKE)) {
            QuadBike quadBike = (QuadBike) vehicle;
            quadBike.engageFourWheelDrive();
            quadBike.toggleWinch(true);
            LOGGER.info("QuadBike: 4wd={}, winch={}",
                    quadBike.isFourWheelDriveActive(), quadBike.isWinchEnabled());
        }
    }
}
