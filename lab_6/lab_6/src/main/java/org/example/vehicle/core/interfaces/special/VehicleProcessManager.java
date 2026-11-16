package org.example.vehicle.core.interfaces.special;

import org.example.vehicle.core.models.Vehicle;

public interface VehicleProcessManager {

    void refuel(Vehicle vehicle);

    void repair(Vehicle vehicle);

    void service(Vehicle vehicle);

    void performTechnicalInspection(Vehicle vehicle);
}
