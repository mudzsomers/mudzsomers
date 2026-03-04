
public class Laptop {
    // Fields
    String brand;
    int ramSize;
    double price;

    // Parameterized constructor
    Laptop(String brand, int ramSize, double price) {
        this.brand = brand;
        this.ramSize = ramSize;
        this.price = price;
    }

    // Method to compare prices
    void comparePrice(Laptop otherLaptop) {
        if (this.price < otherLaptop.price) {
            System.out.println(this.brand + " is cheaper than " + otherLaptop.brand);
        } else if (this.price > otherLaptop.price) {
            System.out.println(otherLaptop.brand + " is cheaper than " + this.brand);
        } else {
            System.out.println("Both laptops cost the same.");
        }
    }

    // Method to display laptop info
    void displayLaptop() {
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ramSize + " GB");
        System.out.println("Price: Kshs" + price);
        System.out.println("---------------------");
    }

    // Main method
    public static void main(String[] args) {
        // Create two laptop objects
        Laptop l1 = new Laptop("Dell", 16, 90000.00);
        Laptop l2 = new Laptop("HP", 8, 70000.00);

        // Display info for both
        System.out.println("Laptop 1:");
        l1.displayLaptop();

        System.out.println("Laptop 2:");
        l2.displayLaptop();

        // Compare their prices
        l1.comparePrice(l2);
    }
}