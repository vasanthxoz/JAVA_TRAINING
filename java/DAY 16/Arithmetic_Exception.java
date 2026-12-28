import java.util.Scanner;
public class Arithmetic_Exception {
    static void divide(int a , int b) throws ArithmeticException{
        if(b==0){
            throw new ArithmeticException();
        }
        System.out.println(a/b);
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = sc.nextInt();
        System.out.print("Enter the second number: ");
        int b = sc.nextInt();
        try{
            divide(a, b);
        }
        catch(ArithmeticException e){
            System.out.println("Zero division error");
        }
        System.out.println("Program completed");
        sc.close();

    }
}
