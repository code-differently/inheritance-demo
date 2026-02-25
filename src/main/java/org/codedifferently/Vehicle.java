package org.codedifferently;

public class Vehicle {

    protected String brand;
    protected int speed;

    public Vehicle() {
        this.brand = "UNKNOWN";
        this.speed = 0;
        System.out.println("[Vehicle()] default constructor ran");
    }

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
        System.out.println("[Vehicle(brand, speed)] constructor ran");
    }

    public void start() {
        System.out.println("Vehicle starting...");
    }

    public void accelerate(int amount) {
        speed += amount;
        System.out.println("Vehicle speed is now " + speed);
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Speed: " + speed);
    }

    // Static method (NOT polymorphic)
    public static void staticStart() {
        System.out.println("Vehicle.staticStart()");
    }

    @Override
    public String toString() {
        return "Vehicle{brand='" + brand + "', speed=" + speed + "}";
    }
}
