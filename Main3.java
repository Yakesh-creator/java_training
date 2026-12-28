package day14;

abstract class Vehicle {

    void start() {
        System.out.println("Vehicle is starting");
    }
    abstract void fueltype();
}

class Car extends Vehicle {

    void fueltype() {
        System.out.println("Car is moving");
    }
}

public class Main3{
    public static void main(String[] args) {

        Car c = new Car();

        c.start();
        c.fueltype();
    }
}