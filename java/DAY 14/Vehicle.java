class vehicle{
    void start(){
        System.out.println("Vehicle starts");
    }
}
class car extends vehicle{
    @Override
    void start(){
        System.out.println("Car starts");
    }
}
class bike extends vehicle{
    @Override
    void start(){
        System.out.println("Bike starts");
    }
}
class bus extends vehicle{
    @Override
    void start(){
        System.out.println("Bus starts");
    }
}
public class Vehicle {
    public static void main(String[] args) {
        vehicle v1 = new car();
        v1.start();
        bike v2 = new bike();
        v2.start();
        bus v3 = new bus();
        v3.start();

    }
}
