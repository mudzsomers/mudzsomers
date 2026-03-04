public class Rectangle {
    // fields
    double length;
    double width;


    // parameterized constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // method to calculate area
    double CalculateArea() {
        return length * width;
    }


    // main method
    public static void main(String[] args) {


        // creating object using parameterized constructor
        Rectangle rect = new Rectangle(5.0, 8.0);


        // displaying area

        System.out.println("Area of Rectangle: " + rect.CalculateArea());

    }
}