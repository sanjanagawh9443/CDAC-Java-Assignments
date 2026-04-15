

public class Vehicle {
    private String brand;
    private String model;
    private int year;

    // Constructor to initialize the vehicle
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Method to display information
    public void displayInfo() {
        System.out.println("Vehicle: " + year + " " + brand + " " + model);
    }

    // Method to simulate starting the engine
    public void startEngine() {
        System.out.println("The engine is starting...");
    }

    public static void main(String[] args) {
        // Creating an instance of Vehicle
        Vehicle myCar = new Vehicle("Toyota", "Corolla", 2024);
        myCar.displayInfo();
        myCar.startEngine();
    }
}
