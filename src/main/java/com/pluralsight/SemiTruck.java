package com.pluralsight;

public class SemiTruck extends Vehicle{

    private String engineType;
    private boolean hasSleeperCab;
    private String cargoType;

    public SemiTruck(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, String transmissionType, int numberOfHeadlights, boolean hasInterior, String engineType, boolean hasSleeperCab, String cargoType) {
        super(color, numberOfPassengers, cargoCapacity, fuelCapacity, transmissionType, numberOfHeadlights, hasInterior);
        this.engineType = engineType;
        this.hasSleeperCab = hasSleeperCab;
        this.cargoType = cargoType;
    }

    public String getEngineType() {
        return engineType;
    }

    public boolean isHasSleeperCab() {
        return hasSleeperCab;
    }

    public String getCargoType() {
        return cargoType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public void setHasSleeperCab(boolean hasSleeperCab) {
        this.hasSleeperCab = hasSleeperCab;
    }

    public void setCargoType(String cargoType) {
        this.cargoType = cargoType;
    }
}
