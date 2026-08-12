// Interface
interface Vehicle {
    void start();
    void stop();
}

// Parent class
class Car {
    String brand;

    Car(String brand) {
        this.brand = brand;
    }

    void displayBrand() {
        System.out.println("Brand: " + brand);
    }
}

// Child class demonstrating inheritance
class ElectricCar extends Car implements Vehicle {

    ElectricCar(String brand) {
        super(brand);
    }

    // Implementing interface methods
    public void start() {
        System.out.println("Electric car starts silently.");
    }

    public void stop() {
        System.out.println("Electric car stops.");
    }

    void charge() {
        System.out.println("Electric car is charging.");
    }
}

// Main class
public class InheritanceInterface {
    public static void main(String[] args) {

        ElectricCar car = new ElectricCar("Tesla");

        car.displayBrand();
        car.start();
        car.charge();
        car.stop();
    }
}