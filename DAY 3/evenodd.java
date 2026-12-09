import java.util.Scanner;
public class evenodd {
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int number=sc.nextInt();
        if(number%2==0){
            System.out.println("Even");
    
        }
        else{
            System.out.println("Odd");
        }
        sc.close();
    }
}