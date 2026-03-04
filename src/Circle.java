
public class Circle {
    // Field
    double radius;

    // Parameterized constructor
    Circle(double radius) {
        this.radius = radius;
    }

    // Method to calculate area
    double getArea() {
        return Math.PI * radius * radius;
    }

    // Main method
    public static void main(String[] args) {
        // Create two Circle objects with different radii
        Circle c1 = new Circle(5);
        Circle c2 = new Circle(7.0);

        // Display their areas
        System.out.println("Area of Circle 1: " + c1.getArea());
        System.out.println("Area of Circle 2: " + c2.getArea());
    }
}