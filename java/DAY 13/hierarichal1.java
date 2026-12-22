class  vehicle{
    void start(){
        System.out.println("Starting");
    }
}
class car extends vehicle{
    void drive(){
        System.out.println("Driving");
    }
}
class boat extends vehicle{
    void sail(){
        System.out.println("Sailing");
    }
}
public class hierarichal1 {
    public static void main(String[] args) {
        car c = new car();
        c.start();
        c.drive();
        boat b = new boat();
        b.start();
        b.sail();

    }
}
