import java.util.function.Consumer;
public class Lambda_WithParameter {
    public static void main(String[] args) {
        Consumer<String> display = name ->{
            System.out.println("Student Name: "+name);
        };
        display.accept("Aravind");
    }


}
