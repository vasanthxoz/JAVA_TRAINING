public class Finally_Exception {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try{
            int c = a/b;
            System.out.println(c);
        }
        catch(ArithmeticException d){
            System.out.println("Zero division error");

        }finally{
            System.out.println("Finally block executed");
        }
        System.out.println("Program completed");
    }
}


