package org.example.reader;

import org.example.entity.Vehicle;
import org.example.entity.enums.VehicleType;
import org.example.exception.InvalidVehicleDataException;
import org.example.factory.VehicleData;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VehicleFileReaderTest {

    @Test
    void readsFileAndSkipsInvalidRows() throws Exception {
        List<Vehicle> vehicles = new VehicleFileReader().readFromClasspath("vehicles.txt");
        assertEquals(10, vehicles.size());
        assertTrue(vehicles.stream().anyMatch(v -> v.getVehicleType() == VehicleType.CAR));
    }

    @Test
    void parseLineWorks() throws Exception {
        VehicleData data = new VehicleFileReader().parseLine(
                "BICYCLE;B-1;Trek;FX;TRKFX30001234567;Owner;HUMAN;21;HYBRID;true");
        assertEquals(VehicleType.BICYCLE, data.getType());
        assertEquals("21", data.getExtra(0));
    }

    @Test
    void parseLineRejectsUnknownType() {
        assertThrows(InvalidVehicleDataException.class,
                () -> new VehicleFileReader().parseLine(
                        "UNKNOWN;1;A;B;VIN12345678901;O;PETROL;1;2;3"));
    }
}
