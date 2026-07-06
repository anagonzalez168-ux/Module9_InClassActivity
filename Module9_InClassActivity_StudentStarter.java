public class Module9_InClassActivity_StudentStarter {

    public static void main(String[] args) {

        Car car = new Car("Toyota", 4);
        car.displayDetails();

        System.out.println();
        Truck truck = new Truck("Ford", 2000);
        truck.displayDetails();

        System.out.println();
        ElectricCar electricCar = new ElectricCar("Tesla", 4, 100);
        electricCar.displayDetails();
        electricCar.chargeBattery();

        System.out.println();
        Vehicle vehicle = electricCar;
        vehicle.displayBrand();
    }
}

class Vehicle {

    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public void displayBrand() {
        System.out.println("Brand: " + brand);
    }
}


class Car extends Vehicle {

    private int numberOfDoors;

    public Car(String brand, int numberOfDoors) {
        super(brand);
        this.numberOfDoors = numberOfDoors;
    }

    public void displayDetails() {
        displayBrand();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}


class Truck extends Vehicle {

    private int payloadCapacity;

    public Truck(String brand, int payloadCapacity) {
        super(brand);
        this.payloadCapacity = payloadCapacity;
    }

    public void displayDetails() {
        displayBrand();
        System.out.println("Payload Capacity: " + payloadCapacity + " lbs");
    }
}


interface Electric {

    void chargeBattery();
}


class ElectricCar extends Car implements Electric {

    private int batteryCapacity;

    public ElectricCar(String brand, int numberOfDoors, int batteryCapacity) {
        super(brand, numberOfDoors);
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void chargeBattery() {
        System.out.println("Charging the battery with capacity: " + batteryCapacity + " kWh.");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
    }
}