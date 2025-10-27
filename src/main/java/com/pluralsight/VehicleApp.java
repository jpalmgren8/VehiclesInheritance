package com.pluralsight;

public class VehicleApp {
    public static void main(String[] args) {

        // Making new instance of a car called sedan

        Car sedan = new Car("Red", 4, 10, 15, "Automatic", 2, true, true);

        sedan.setColor("Black");
        sedan.setNumberOfPassengers(5);

        // Sout using .get which works no matter what access level the parent class
        // variables are set as

        System.out.println("Your brand new car's color is " + sedan.getColor());
        System.out.println("The car can carry " + sedan.getNumberOfPassengers() + " passengers");

        // Sout now using the shared protected variables from the parent class Vehicle
        // Did not have to use getters to find the car object's values

        System.out.println("Your brand new car's color is " + sedan.color);
        System.out.println("The car can carry " + sedan.numberOfPassengers + " passengers");

        // New instance of moped called speed demon

        Moped speedDemon = new Moped("Orange", 1, 1, 1, "Automatic", 1, false, true);

        speedDemon.setColor("Yellow");
        speedDemon.setNumberOfPassengers(2);
        speedDemon.setCargoCapacity(0);
        speedDemon.setFuelCapacity(2);
        speedDemon.setHasInterior(false);
        speedDemon.setTransmissionType("Manual");

        System.out.println("===[Speed demon moped details]===");
        System.out.println("Color: " + speedDemon.color);
        System.out.println("Number of passengers: " + speedDemon.numberOfPassengers);
        System.out.println("Cargo Capacity: " + speedDemon.cargoCapacity);
        System.out.println("Fuel Capacity: " + speedDemon.fuelCapacity);
        System.out.println("Number of headlights: " + speedDemon.numberOfHeadlights);
        System.out.println("Interior: " + speedDemon.hasInterior);
        System.out.println("Transmission: " + speedDemon.transmissionType);
        System.out.println("Special license: " + speedDemon.isSpecialLicense());

    }
}
