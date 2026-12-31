import java.util.function.Consumer;
import java.util.Scanner;
public class OddEven {
    public static void main(String[] args) {
        Consumer<Integer> oddeven=n->{
            if(n%2==0){
                System.out.println("Even");
            }
            else{
                System.out.println("Odd");
            }
        };
        
        System.out.print("Enter number: ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        oddeven.accept(a);
        sc.close();
        
    }
}