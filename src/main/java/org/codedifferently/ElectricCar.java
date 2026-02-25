package org.codedifferently;

public class ElectricCar extends Car {

    private int batteryPercent;

    public ElectricCar(String brand, int speed, int numberOfDoors, int batteryPercent) {
        super(brand, speed, numberOfDoors);
        this.batteryPercent = batteryPercent;
        System.out.println("[ElectricCar(...)] constructor ran");
    }

    @Override
    public void start() {
        System.out.println("ElectricCar starting silently... ⚡");
    }

    public void charge(int amount) {
        batteryPercent = Math.min(100, batteryPercent + amount);
        System.out.println("Battery now: " + batteryPercent + "%");
    }

    @Override
    public String toString() {
        return "ElectricCar{brand='" + brand + "', speed=" + speed +
                ", batteryPercent=" + batteryPercent + "%}";
    }
}