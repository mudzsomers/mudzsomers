
public class Person {
    // Fields
    String name;
    int age;

    // Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to greet another person
    void greet(Person anotherPerson) {
        System.out.println("Hello " + anotherPerson.name + ", I'm " + this.name + "!");
    }

    // Main method
    public static void main(String[] args) {
        // Create two people
        Person p1 = new Person("Marlyn", 21);
        Person p2 = new Person("Aisha", 20);

        // Make them greet each other
        p1.greet(p2);
        p2.greet(p1);
    }
}