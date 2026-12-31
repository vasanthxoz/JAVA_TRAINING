class Box<T>{
    T value;

    Box(T value){
        this.value = value;
    }
    void display(){
        System.out.println("Value: "+value);
    }
}
public class Generic_Class {
    public static void main(String[] args) {
        Box<Integer> obj1 = new Box<>(100);
        Box<String> obj2 = new Box<>("Java");
        Box<Double> obj3 = new Box<>(77.77);

        obj1.display();
        obj2.display();
        obj3.display();
        

    }
}
