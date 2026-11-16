package org.example.vehicle.services;

import org.example.vehicle.core.interfaces.special.VehicleProcessManager;
import org.example.vehicle.core.interfaces.special.ScooterSpecialProcessor;
import org.example.vehicle.core.models.Vehicle;

public class ScooterProcessService implements VehicleProcessManager, ScooterSpecialProcessor {


    @Override
    public void refuel(Vehicle vehicle) {
        System.out.println("connecting electric scooter " + vehicle.getBrand() + " to the charging station...");
        vehicle.setEnergyLevel(100.0);
        System.out.println("-> battery fully charged. current charge level: 100%.");
    }

    @Override
    public void repair(Vehicle vehicle) {
        System.out.println("scooter is in the workshop. replacing worn tire of the motor-wheel...");
        vehicle.setBroken(false);
        System.out.println("-> repair completed. scooter is ready for rides.");
    }

    @Override
    public void service(Vehicle vehicle) {
        System.out.println("routine maintenance: tightening all bolted connections, checking brake pads, and deck waterproofing.");
        System.out.println("-> technical maintenance successfully finished.");
    }

    @Override
    public void performTechnicalInspection(Vehicle vehicle) {
        System.out.println("checking scooter safety: testing electronic brake, steering column play, and headlight...");
        if (!vehicle.isBroken()) {
            vehicle.setInspectionPassed(true);
            System.out.println("-> inspection successfully passed.");
        } else {
            System.out.println("-> [error] inspection failed: dangerous malfunctions detected!");
        }
    }


    @Override
    public void serviceFoldingMechanism(Vehicle vehicle) {
        System.out.println("disassembling the steering folding mechanism, cleaning dust, replacing the split ring, and applying grease...");
        System.out.println("-> folding mechanism adjusted, handlebar play completely eliminated.");
    }

    @Override
    public void diagnosticBatteryCells(Vehicle vehicle) {
        System.out.println("connecting the scooter battery to the diagnostic bench. checking voltage imbalance across parallel cell rows...");
        System.out.println("-> cell balancing is normal. remaining battery capacity: 94%.");
    }
}
