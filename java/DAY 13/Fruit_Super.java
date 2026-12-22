class Fruit {
    String name = "Mango";
}
class Juice extends Fruit{
    String name = "Apple Juice";
    void display(){
        System.out.println(name);
        System.out.println(super.name);
    }
}
public class Fruit_Super{
    public static void main(String[] args) {
        Juice c = new Juice();
        c.display();
    }

}