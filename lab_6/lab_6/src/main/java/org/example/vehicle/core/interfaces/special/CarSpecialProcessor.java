package org.example.vehicle.core.interfaces.special;

import org.example.vehicle.core.models.Vehicle;

public interface CarSpecialProcessor {

    void runElectronicDiagnostics(Vehicle vehicle);

    void checkClimateControl(Vehicle vehicle);
}
