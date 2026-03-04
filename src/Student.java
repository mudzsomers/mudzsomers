
public class Student{
    String name;
    int age;

    //default constructor

    public Student(){
        name="Unknown";
        age=0;
    }
    //parameterised constructor
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    //method to display the information
    void displayInfo(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
    //the main method
    public static void main(String[] args) {
        //creating objec using the default constructor
        Student s1=new Student();

        //using the parameterised method object creation
        Student s2=new Student("Marlyn",20);

        //displaying info
        System.out.println("Student 1: ");
        s1.displayInfo();


        System.out.println("Student 2: ");
        s2.displayInfo(); System.out.println("Student 2: ");
        s2.displayInfo();

    }

}
