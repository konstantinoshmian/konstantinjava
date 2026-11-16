package org.example.vehicle.core.models;

public class Vehicle {
    private String registrationNumber;
    private String brand;
    private String model;
    private String vinNumber;
    private String owner;
    private String propulsionType;

    private double energyLevel; // Уровень топлива или заряда батареи (0.0 - 100.0)
    private boolean isBroken;
    private boolean isInspectionPassed;
    private VehicleType type;

    public enum VehicleType {
        CAR, BICYCLE, SCOOTER, MOTORCYCLE, QUAD_BIKE
    }

    public Vehicle(String registrationNumber, String brand, String model, String vinNumber,
                   String owner, String propulsionType, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.model = model;
        this.vinNumber = vinNumber;
        this.owner = owner;
        this.propulsionType = propulsionType;
        this.type = type;
        this.energyLevel = 100.0; // изначально заправлен
        this.isBroken = false;    // изначально исправен
        this.isInspectionPassed = false;
    }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getVinNumber() { return vinNumber; }
    public void setVinNumber(String vinNumber) { this.vinNumber = vinNumber; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getPropulsionType() { return propulsionType; }
    public void setPropulsionType(String propulsionType) { this.propulsionType = propulsionType; }

    public double getEnergyLevel() { return energyLevel; }
    public void setEnergyLevel(double energyLevel) { this.energyLevel = energyLevel; }

    public boolean isBroken() { return isBroken; }
    public void setBroken(boolean broken) { isBroken = broken; }

    public boolean isInspectionPassed() { return isInspectionPassed; }
    public void setInspectionPassed(boolean inspectionPassed) { isInspectionPassed = inspectionPassed; }

    public VehicleType getType() { return type; }
    public void setType(VehicleType type) { this.type = type; }
}
