package constructorassignments;

public class Car {

    
    String make;
    String model;
    int year;

    // Parameterized constructor
    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Default constructor
    public Car() {
        this.make = "Unknown";
        this.model = "Unknown";
        this.year = 0 ;  //(int value can not be Unknown)
    }

    // Method to display car details
    public void displayInfo() {
        System.out.println("Make: " + make + ", Model: " + model + ", Year: " + year);
    }

    public static void main(String[] args) {

        // Using default constructor
        Car car1 = new Car();

        // Using parameterized constructor
        Car car2 = new Car("Toyota", "ToyotaABC", 2022);
        Car car3 = new Car("Honda", "CivicABC", 2021);

        // Print details
        car1.displayInfo();
        car2.displayInfo();
        car3.displayInfo();
    }
}


