public class Car{
    String brand;
    int speed;
    //defauklt constructor
    Car(){
        brand="Unknown";
        speed=0;

    }
    //parameterised constructor
    Car(String brand,int speed){
        this();
        this.brand=brand;
        this.speed=speed;

    }
    void displayCar(){
        System.out.println("The car brand is: "+brand);
        System.out.println("The car speed is: "+speed+ " km/hr" );

    }
    public static void main(String[] args){
        //creating objects
        Car car1=new Car();
        Car car2=new Car("BMW",128);


        //DISPLAYING
        System.out.println("CAR 1: ");
        car1.displayCar();
        System.out.println( "CAR 2: ");
        car2.displayCar();
    }
}