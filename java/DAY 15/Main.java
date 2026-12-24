abstract class Vehicle{
    String brand;
    void start(){
        System.out.println("Vehicle Started");
    }
    abstract void fueltype();
}
class Car extends Vehicle{
    void fueltype(){
        System.out.println("Diesel");
    }
}
class bike extends Vehicle{
    void fueltype(){
        System.out.println("Petrol");
    }
}
public class Main {
    public static void main(String[] args) {
        Car c = new Car();
        bike b = new bike();
        c.fueltype();
        b.fueltype();
    }
}
