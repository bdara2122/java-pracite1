// VehicleDemo.java
public class VehicleDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4);
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2019);

        car.start();
        motorcycle.start();
    }
}

abstract class Vehicle {
    protected  String brand;
    protected  int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public void start() {
        System.out.println("Транспортное средство заведено");
    }
}

class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String brand, int year, int numberOfDoors) {
        super(brand, year);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void start() {
        System.out.println("Автомобиль " + getBrand() + " заведён");
    }
}

class Motorcycle extends Vehicle {
    public Motorcycle(String brand, int year) {
        super(brand, year);
    }

    @Override
    public void start() {
        System.out.println("Мотоцикл " + getBrand() + " заведён");
    }
}