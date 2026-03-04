
public class Animal{

    //fields
    String sound;
    int numberOfLegs;
    // constructors
    public  Animal(String sound, int numberOfLegs) {
        this.sound = sound;
        this.numberOfLegs = numberOfLegs;
    }
    public static void main(String[] args){

        //creating an object
        Animal dog =new Animal("Bark",4);
        //printing
        System.out.println("Dog sound: "+dog.sound);
        System.out.println("Number of legs: "+dog.numberOfLegs);
    }
}
