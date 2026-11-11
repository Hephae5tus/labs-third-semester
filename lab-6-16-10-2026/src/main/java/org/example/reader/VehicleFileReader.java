package org.example.reader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.Vehicle;
import org.example.entity.enums.VehicleType;
import org.example.exception.InvalidVehicleDataException;
import org.example.factory.ConcreteVehicleCreator;
import org.example.factory.VehicleCreator;
import org.example.factory.VehicleData;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class VehicleFileReader {

    private static final Logger LOGGER = LogManager.getLogger(VehicleFileReader.class);

    private final VehicleCreator creator;

    public VehicleFileReader() {
        this.creator = new ConcreteVehicleCreator();
    }

    public List<Vehicle> readFromClasspath(String resourceName) throws IOException {
        InputStream stream = getClass().getClassLoader().getResourceAsStream(resourceName);
        if (stream == null) {
            throw new IOException("Resource not found: " + resourceName);
        }

        List<Vehicle> vehicles = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                try {
                    vehicles.add(creator.create(parseLine(line)));
                } catch (Exception ex) {
                    LOGGER.warn("Skip line {}: {}", lineNumber, ex.getMessage());
                }
            }
        }
        LOGGER.info("Loaded {} vehicles", vehicles.size());
        return vehicles;
    }

    VehicleData parseLine(String line) throws InvalidVehicleDataException {
        String[] parts = line.split(";", -1);
        if (parts.length < 7) {
            throw new InvalidVehicleDataException("Not enough fields");
        }

        VehicleType type;
        try {
            type = VehicleType.valueOf(parts[0].trim().toUpperCase());
        } catch (Exception ex) {
            throw new InvalidVehicleDataException("Unknown type: " + parts[0]);
        }

        String[] extras = new String[parts.length - 7];
        System.arraycopy(parts, 7, extras, 0, extras.length);

        return new VehicleData(
                type,
                parts[1].trim(),
                parts[2].trim(),
                parts[3].trim(),
                parts[4].trim(),
                parts[5].trim(),
                parts[6].trim(),
                extras
        );
    }
}
