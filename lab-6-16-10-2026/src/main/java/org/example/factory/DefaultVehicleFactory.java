package org.example.factory;

import org.example.entity.Bicycle;
import org.example.entity.Car;
import org.example.entity.Motorcycle;
import org.example.entity.QuadBike;
import org.example.entity.Scooter;
import org.example.entity.Vehicle;
import org.example.entity.enums.BodyType;
import org.example.entity.enums.DriveType;
import org.example.entity.enums.FrameType;
import org.example.entity.enums.PropulsionType;
import org.example.exception.InvalidVehicleDataException;

public class DefaultVehicleFactory implements VehicleFactory {

    @Override
    public Vehicle createVehicle(VehicleData data) throws InvalidVehicleDataException {
        if (data == null || data.getType() == null) {
            throw new InvalidVehicleDataException("Empty vehicle data");
        }
        if (isBlank(data.getRegistrationNumber()) || isBlank(data.getBrand())
                || isBlank(data.getModel()) || isBlank(data.getVin()) || isBlank(data.getOwner())) {
            throw new InvalidVehicleDataException("Required field is empty");
        }
        if (data.getVin().length() < 11) {
            throw new InvalidVehicleDataException("VIN is too short");
        }
        if (data.getExtras().length < 3) {
            throw new InvalidVehicleDataException("Not enough extra fields");
        }

        PropulsionType propulsion;
        try {
            propulsion = PropulsionType.valueOf(data.getPropulsion().trim().toUpperCase());
        } catch (Exception ex) {
            throw new InvalidVehicleDataException("Unknown propulsion: " + data.getPropulsion());
        }

        return switch (data.getType()) {
            case CAR -> new Car(
                    data.getRegistrationNumber(), data.getBrand(), data.getModel(),
                    data.getVin(), data.getOwner(), propulsion,
                    parseInt(data.getExtra(0)),
                    BodyType.valueOf(data.getExtra(1).trim().toUpperCase()),
                    parseDouble(data.getExtra(2))
            );
            case BICYCLE -> new Bicycle(
                    data.getRegistrationNumber(), data.getBrand(), data.getModel(),
                    data.getVin(), data.getOwner(), propulsion,
                    parseInt(data.getExtra(0)),
                    FrameType.valueOf(data.getExtra(1).trim().toUpperCase()),
                    Boolean.parseBoolean(data.getExtra(2))
            );
            case SCOOTER -> new Scooter(
                    data.getRegistrationNumber(), data.getBrand(), data.getModel(),
                    data.getVin(), data.getOwner(), propulsion,
                    Boolean.parseBoolean(data.getExtra(0)),
                    parseInt(data.getExtra(1)),
                    Boolean.parseBoolean(data.getExtra(2))
            );
            case MOTORCYCLE -> new Motorcycle(
                    data.getRegistrationNumber(), data.getBrand(), data.getModel(),
                    data.getVin(), data.getOwner(), propulsion,
                    parseDouble(data.getExtra(0)),
                    Boolean.parseBoolean(data.getExtra(1)),
                    parseInt(data.getExtra(2))
            );
            case QUADBIKE -> new QuadBike(
                    data.getRegistrationNumber(), data.getBrand(), data.getModel(),
                    data.getVin(), data.getOwner(), propulsion,
                    parseDriveType(data.getExtra(0)),
                    parseInt(data.getExtra(1)),
                    Boolean.parseBoolean(data.getExtra(2))
            );
        };
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private int parseInt(String value) throws InvalidVehicleDataException {
        try {
            int number = Integer.parseInt(value.trim());
            if (number <= 0) {
                throw new InvalidVehicleDataException("Number must be positive: " + value);
            }
            return number;
        } catch (NumberFormatException ex) {
            throw new InvalidVehicleDataException("Invalid number: " + value);
        }
    }

    private double parseDouble(String value) throws InvalidVehicleDataException {
        try {
            double number = Double.parseDouble(value.trim());
            if (number <= 0) {
                throw new InvalidVehicleDataException("Number must be positive: " + value);
            }
            return number;
        } catch (NumberFormatException ex) {
            throw new InvalidVehicleDataException("Invalid number: " + value);
        }
    }

    private DriveType parseDriveType(String value) throws InvalidVehicleDataException {
        String normalized = value.trim().toUpperCase();
        if ("4WD".equals(normalized) || "FOUR_WD".equals(normalized)) {
            return DriveType.FOUR_WD;
        }
        if ("2WD".equals(normalized) || "TWO_WD".equals(normalized)) {
            return DriveType.TWO_WD;
        }
        throw new InvalidVehicleDataException("Unknown drive type: " + value);
    }
}
