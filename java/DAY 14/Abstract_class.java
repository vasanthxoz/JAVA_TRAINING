abstract class vehicle{
    void start(){
        System.out.println("Vehicle is starting");
    }
}
class Car extends vehicle{
    void drive(){
        System.out.println("Car is moving");
    }
}
public class Abstract_class {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.drive();
    }
}
