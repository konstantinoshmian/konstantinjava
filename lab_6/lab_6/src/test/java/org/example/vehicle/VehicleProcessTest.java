package org.example.vehicle;

import org.example.vehicle.core.models.Vehicle;
import org.example.vehicle.core.models.Vehicle.VehicleType;
import org.example.vehicle.services.CarProcessService;
import org.example.vehicle.services.ScooterProcessService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleProcessTest {

    @Test
    void testCarInspectionFailsWhenBroken() {
        Vehicle car = new Vehicle("a123bc", "toyota", "camry", "vin111", "john", "ice", VehicleType.CAR);
        car.setBroken(true);
        CarProcessService carService = new CarProcessService();

        carService.performTechnicalInspection(car);

        assertFalse(car.isInspectionPassed(), "broken car should not pass technical inspection");
    }

    @Test
    void testCarRepairAndInspectionSuccess() {
        Vehicle car = new Vehicle("a123bc", "toyota", "camry", "vin111", "john", "ice", VehicleType.CAR);
        car.setBroken(true);
        CarProcessService carService = new CarProcessService();

        carService.repair(car);
        carService.performTechnicalInspection(car);

        assertFalse(car.isBroken(), "car should be repaired");
        assertTrue(car.isInspectionPassed(), "repaired car should pass technical inspection");
    }

    @Test
    void testScooterRefuelRestoresEnergy() {
        Vehicle scooter = new Vehicle("none", "xiaomi", "m365", "none", "kate", "electric", VehicleType.SCOOTER);
        scooter.setEnergyLevel(15.0);
        ScooterProcessService scooterService = new ScooterProcessService();

        scooterService.refuel(scooter);

        assertEquals(100.0, scooter.getEnergyLevel(), "scooter battery should be charged to 100%");
    }

    @Test
    void testVehicleInfoModification() {
        Vehicle car = new Vehicle("a123bc", "toyota", "camry", "vin111", "john", "ice", VehicleType.CAR);

        car.setOwner("alex");
        car.setRegistrationNumber("x999xx");

        assertEquals("alex", car.getOwner());
        assertEquals("x999xx", car.getRegistrationNumber());
    }
}
