package com.pluralsight;

public class Car extends Vehicle{

    private boolean hasBackupCamera;

    public Car(String color, int numberOfPassengers, int cargoCapacity, int fuelCapacity, String transmissionType, int numberOfHeadlights, boolean hasInterior, boolean hasBackupCamera) {
        super(color, numberOfPassengers, cargoCapacity, fuelCapacity, transmissionType, numberOfHeadlights, hasInterior);
        this.hasBackupCamera = hasBackupCamera;
    }

    public boolean isHasBackupCamera() {
        return hasBackupCamera;
    }

    public void setHasBackupCamera(boolean hasBackupCamera) {
        this.hasBackupCamera = hasBackupCamera;
    }
}
