package org.codedifferently;

public class Car extends Vehicle {

    private int numberOfDoors;

    public Car() {
        super(); // calls Vehicle()
        this.numberOfDoors = 4;
        System.out.println("[Car()] default constructor ran");
    }

    public Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed); // calls Vehicle(brand, speed)
        this.numberOfDoors = numberOfDoors;
        System.out.println("[Car(brand, speed, doors)] constructor ran");
    }

    @Override
    public void start() {
        System.out.println("Car starting with ignition...");
    }

    // Extending behavior (calling parent method)
    public void startThenHonk() {
        super.start(); // Vehicle start
        System.out.println("...then car does its thing: Beep beep!");
    }

    public void honk() {
        System.out.println("Beep beep!");
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    // Static method hiding (NOT overriding)
    public static void staticStart() {
        System.out.println("Car.staticStart()");
    }

    @Override
    public String toString() {
        return "Car{brand='" + brand + "', speed=" + speed + ", doors=" + numberOfDoors + "}";
    }
}