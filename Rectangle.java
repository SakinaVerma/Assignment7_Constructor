package constructorassignments;

public class Rectangle {


    double length;
    double width;

    // Default constructor created with 0.0
    public Rectangle() {
        this.length = 0.0;
        this.width = 0.0;
    }

    // This is Parameterized constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Method to calculate area
    public double calculateArea() {
        return length * width;
    }

    
    public static void main(String[] args) {

        // Using default constructor
        Rectangle rect1 = new Rectangle();
        double area1 = rect1.calculateArea();
        System.out.println("Area of Rectangle using default constructor  : " + area1);

        // Using parameterized constructor
        Rectangle rect2 = new Rectangle(5.0, 3.0);
        double area2 = rect2.calculateArea();
        System.out.println("Area of Rectangle using parameterized constructor: " + area2);
    }
}
