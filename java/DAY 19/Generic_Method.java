public class Generic_Method {
    public static <T> void display(T value){
        System.out.println("Value: "+value);

    }
    public static void main(String[] args) {
        display(100);
        display("Java Programming");
        display(45.37);
        display("A");
    }
}
