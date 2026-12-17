import java.util.Scanner;
public class Arithmetic_operations {
    static int add(int a, int b){
        int sum = a+b;
        return sum;
    }
    static int sub(int a, int b){
        int sub = a-b;
        return sub;
    }
    static int mul(int a, int b){
        int mul = a*b;
        return mul;
    }
    static int div(int a, int b){
        int div = a/b;
        return div;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = sc.nextInt();
        System.out.print("Enter the second number: ");
        int b = sc.nextInt();
        System.out.println("Add: " +add(a,b));
        System.out.println("Sub: "+sub(a,b));
        System.out.println("Multiplication: "+mul(a,b));
        System.out.println("Division: "+div(a,b));
        sc.close();

    }
}
