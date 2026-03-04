
public class Employee {
    // Fields
    String name;
    double salary;

    // Constructor
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method to raise salary by a percentage
    void raiseSalary(double percent) {
        this.salary = this.salary + (this.salary * percent / 100);
    }

    // Method to display employee details
    void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    // Main method
    public static void main(String[] args) {
        Employee e1 = new Employee("Marlyn", 9000);
        Employee e2 = new Employee("Joan", 6000);

        System.out.println("Before raise:");
        e1.displayEmployee();
        e2.displayEmployee();

        // Apply raise
        e1.raiseSalary(10); // 10% raise
        e2.raiseSalary(20); // 20% raise

        System.out.println("\nAfter raise:");
        e1.displayEmployee();
        e2.displayEmployee();
    }
}