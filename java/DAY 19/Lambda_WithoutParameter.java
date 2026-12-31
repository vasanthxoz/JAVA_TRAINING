public class Lambda_WithoutParameter {
    public static void main(String[] args) {
        Runnable r = ()->{
            System.out.println("Hello Java");
        };
        r.run();
    }
}
