package org.codedifferently;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        System.out.println("\n=== 1) Constructor order + basic inheritance ===");
        Car c1 = new Car("Toyota", 50, 4);
        c1.displayInfo();

        System.out.println("\n=== 2) Overriding ===");
        c1.start(); // Car version runs

        System.out.println("\n=== 3) super.method() (extend behavior) ===");
        c1.startThenHonk();

        System.out.println("\n=== 4) Dynamic Method Dispatch (Polymorphism) ===");
        Vehicle v1 = new Car("Honda", 60, 2);
        v1.start();          // Car start() runs (runtime decision)
        v1.accelerate(10);   // Vehicle method runs (inherited)

        System.out.println("\n=== 5) Array of parent type ===");
        Vehicle[] garage = {
                new Vehicle("Generic", 10),
                new Car("Nissan", 40, 4),
                new ElectricCar("Tesla", 0, 4, 80)
        };

        for (Vehicle v : garage) {
            System.out.println(v);  // toString() (polymorphic)
            v.start();              // start() (polymorphic)
        }

        System.out.println("\n=== 8) Static method hiding (not polymorphism) ===");
        Vehicle.staticStart(); // Vehicle.staticStart
        Car.staticStart();     // Car.staticStart

        Vehicle v2 = new Car("Kia", 30, 4);
        v2.staticStart(); // This calls Vehicle.staticStart() because static is based on reference type

        System.out.println("\n=== 9) Abstract class demo ===");
        Animal dog = new Dog("Rex");
        dog.sleep();
        dog.makeSound();
    }
}